package com.finanzas.app;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.splashscreen.SplashScreen;
import com.finanzas.app.ui.LoginActivity;
import com.finanzas.app.ui.DashboardActivity;
import com.finanzas.app.util.TokenManager;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        // Instalar Splash Screen
        SplashScreen splashScreen = SplashScreen.installSplashScreen(this);

        super.onCreate(savedInstanceState);

        // Verificar si hay sesión activa
        if (TokenManager.isLoggedIn(this)) {
            // Usuario ya tiene sesión, ir al Dashboard
            startActivity(new Intent(this, DashboardActivity.class));
        } else {
            // No hay sesión, ir al Login
            startActivity(new Intent(this, LoginActivity.class));
        }

        finish();
    }
}
