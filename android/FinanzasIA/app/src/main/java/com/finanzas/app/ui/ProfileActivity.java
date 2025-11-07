package com.finanzas.app.ui;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.finanzas.app.databinding.ActivityProfileBinding;
import com.finanzas.app.util.TokenManager;

public class ProfileActivity extends AppCompatActivity {

    private ActivityProfileBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityProfileBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setSupportActionBar(binding.toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setTitle("Perfil");

        loadUserData();
    }

    private void loadUserData() {
        String nombre = TokenManager.getUserName(this);
        String email = TokenManager.getUserEmail(this);

        binding.tvNombre.setText(nombre);
        binding.tvEmail.setText(email);
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
