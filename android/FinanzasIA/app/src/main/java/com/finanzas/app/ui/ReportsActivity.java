package com.finanzas.app.ui;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.finanzas.app.databinding.ActivityReportsBinding;

public class ReportsActivity extends AppCompatActivity {

    private ActivityReportsBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityReportsBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setSupportActionBar(binding.toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setTitle("Reportes");

        // TODO: Implementar gráficos con MPAndroidChart
        binding.tvPlaceholder.setText("Reportes y gráficos próximamente");
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
