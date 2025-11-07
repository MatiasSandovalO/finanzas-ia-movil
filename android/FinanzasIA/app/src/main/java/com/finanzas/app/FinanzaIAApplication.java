package com.finanzas.app;

import android.app.Application;
import android.util.Log;

public class FinanzaIAApplication extends Application {

    private static final String TAG = "FinanzaIAApp";

    @Override
    public void onCreate() {
        super.onCreate();
        Log.d(TAG, "Aplicación iniciada");
    }
}
