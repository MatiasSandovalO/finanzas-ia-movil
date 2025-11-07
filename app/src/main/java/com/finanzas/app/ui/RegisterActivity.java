package com.finanzas.app.ui;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import com.finanzas.app.databinding.ActivityRegisterBinding;
import com.finanzas.app.viewmodel.AuthViewModel;

public class RegisterActivity extends AppCompatActivity {

    private ActivityRegisterBinding binding;
    private AuthViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityRegisterBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        viewModel = new ViewModelProvider(this).get(AuthViewModel.class);

        setupListeners();
    }

    private void setupListeners() {
        binding.btnRegister.setOnClickListener(v -> handleRegister());

        binding.tvLogin.setOnClickListener(v -> finish());

        binding.toolbar.setNavigationOnClickListener(v -> finish());
    }

    private void handleRegister() {
        String nombre = binding.etNombre.getText().toString().trim();
        String email = binding.etEmail.getText().toString().trim();
        String password = binding.etPassword.getText().toString().trim();
        String confirmPassword = binding.etConfirmPassword.getText().toString().trim();

        // Validaciones
        if (nombre.isEmpty()) {
            binding.etNombre.setError("El nombre es requerido");
            return;
        }

        if (email.isEmpty()) {
            binding.etEmail.setError("El email es requerido");
            return;
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            binding.etEmail.setError("Email inválido");
            return;
        }

        if (password.isEmpty()) {
            binding.etPassword.setError("La contraseña es requerida");
            return;
        }

        if (password.length() < 6) {
            binding.etPassword.setError("La contraseña debe tener al menos 6 caracteres");
            return;
        }

        if (!password.equals(confirmPassword)) {
            binding.etConfirmPassword.setError("Las contraseñas no coinciden");
            return;
        }

        // Mostrar loading
        binding.progressBar.setVisibility(View.VISIBLE);
        binding.btnRegister.setEnabled(false);

        // Llamar al ViewModel
        viewModel.register(nombre, email, password).observe(this, result -> {
            binding.progressBar.setVisibility(View.GONE);
            binding.btnRegister.setEnabled(true);

            if (result.isSuccess()) {
                Toast.makeText(this, "Registro exitoso. Por favor inicia sesión", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this, result.getError(), Toast.LENGTH_LONG).show();
            }
        });
    }
}
