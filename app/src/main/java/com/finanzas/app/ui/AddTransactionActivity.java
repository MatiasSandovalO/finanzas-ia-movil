package com.finanzas.app.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import com.finanzas.app.R;
import com.finanzas.app.databinding.ActivityAddTransactionBinding;
import com.finanzas.app.model.Categoria;
import com.finanzas.app.model.TransaccionRequest;
import com.finanzas.app.repository.FinanzasRepository;
import com.finanzas.app.util.Constants;
import com.finanzas.app.viewmodel.TransaccionViewModel;
import com.google.android.material.datepicker.MaterialDatePicker;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class AddTransactionActivity extends AppCompatActivity {

    private ActivityAddTransactionBinding binding;
    private TransaccionViewModel viewModel;
    private List<Categoria> categorias = new ArrayList<>();
    private Long selectedCategoriaId = null;
    private String selectedDate;
    private String selectedTipo = Constants.TIPO_GASTO;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityAddTransactionBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setSupportActionBar(binding.toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setTitle("Nueva Transacción");

        viewModel = new ViewModelProvider(this).get(TransaccionViewModel.class);

        // Fecha actual por defecto
        SimpleDateFormat sdf = new SimpleDateFormat(Constants.DATE_FORMAT_API, Locale.getDefault());
        selectedDate = sdf.format(new Date());
        binding.tvDate.setText(new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(new Date()));

        setupListeners();
        loadCategorias();
    }

    private void setupListeners() {
        // Selector de tipo (Gasto/Ingreso)
        binding.chipGasto.setOnClickListener(v -> {
            selectedTipo = Constants.TIPO_GASTO;
            binding.chipGasto.setChecked(true);
            binding.chipIngreso.setChecked(false);
            loadCategorias(); // Recargar categorías según el tipo
        });

        binding.chipIngreso.setOnClickListener(v -> {
            selectedTipo = Constants.TIPO_INGRESO;
            binding.chipIngreso.setChecked(true);
            binding.chipGasto.setChecked(false);
            loadCategorias(); // Recargar categorías según el tipo
        });

        // Selector de fecha
        binding.btnSelectDate.setOnClickListener(v -> showDatePicker());

        // Botón guardar
        binding.btnSave.setOnClickListener(v -> handleSave());
    }

    private void showDatePicker() {
        MaterialDatePicker<Long> picker = MaterialDatePicker.Builder.datePicker()
                .setTitleText("Seleccionar fecha")
                .setSelection(MaterialDatePicker.todayInUtcMilliseconds())
                .build();

        picker.addOnPositiveButtonClickListener(selection -> {
            Date date = new Date(selection);
            SimpleDateFormat sdfApi = new SimpleDateFormat(Constants.DATE_FORMAT_API, Locale.getDefault());
            SimpleDateFormat sdfDisplay = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());

            selectedDate = sdfApi.format(date);
            binding.tvDate.setText(sdfDisplay.format(date));
        });

        picker.show(getSupportFragmentManager(), "DATE_PICKER");
    }

    private void loadCategorias() {
        FinanzasRepository repository = new FinanzasRepository(this);
        repository.getCategorias().observe(this, result -> {
            if (result.isSuccess() && result.getData() != null) {
                // Filtrar categorías por tipo
                categorias.clear();
                for (Categoria cat : result.getData()) {
                    if (cat.getTipoTransaccion().equals(selectedTipo)) {
                        categorias.add(cat);
                    }
                }

                // Crear lista de nombres para el Spinner
                List<String> nombres = new ArrayList<>();
                for (Categoria cat : categorias) {
                    nombres.add(cat.getNombre());
                }

                ArrayAdapter<String> adapter = new ArrayAdapter<>(
                        this,
                        android.R.layout.simple_spinner_item,
                        nombres
                );
                adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                binding.spinnerCategoria.setAdapter(adapter);
            }
        });
    }

    private void handleSave() {
        String montoStr = binding.etMonto.getText().toString().trim();
        String descripcion = binding.etDescripcion.getText().toString().trim();
        String comercio = binding.etComercio.getText().toString().trim();

        // Validaciones
        if (montoStr.isEmpty()) {
            binding.etMonto.setError("El monto es requerido");
            return;
        }

        BigDecimal monto;
        try {
            monto = new BigDecimal(montoStr);
        } catch (NumberFormatException e) {
            binding.etMonto.setError("Monto inválido");
            return;
        }

        int categoriaPosition = binding.spinnerCategoria.getSelectedItemPosition();
        if (categoriaPosition < 0 || categorias.isEmpty()) {
            Toast.makeText(this, "Selecciona una categoría", Toast.LENGTH_SHORT).show();
            return;
        }

        selectedCategoriaId = categorias.get(categoriaPosition).getId();

        // Crear request
        TransaccionRequest request = new TransaccionRequest();
        request.setMonto(monto);
        request.setCategoriaId(selectedCategoriaId);
        request.setTipo(selectedTipo);
        request.setFecha(selectedDate);
        request.setDescripcion(descripcion.isEmpty() ? null : descripcion);
        request.setComercio(comercio.isEmpty() ? null : comercio);
        request.setEsRecurrente(false);

        // Mostrar loading
        binding.progressBar.setVisibility(View.VISIBLE);
        binding.btnSave.setEnabled(false);

        // Guardar transacción
        viewModel.crearTransaccion(request).observe(this, result -> {
            binding.progressBar.setVisibility(View.GONE);
            binding.btnSave.setEnabled(true);

            if (result.isSuccess()) {
                Toast.makeText(this, "Transacción guardada", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this, result.getError(), Toast.LENGTH_LONG).show();
            }
        });
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
