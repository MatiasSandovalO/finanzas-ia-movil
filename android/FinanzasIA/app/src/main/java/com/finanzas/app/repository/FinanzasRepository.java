package com.finanzas.app.repository;

import android.content.Context;
import android.util.Log;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.finanzas.app.model.*;
import com.finanzas.app.network.ApiService;
import com.finanzas.app.network.RetrofitClient;
import com.finanzas.app.util.TokenManager;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import java.util.List;

public class FinanzasRepository {

    private static final String TAG = "FinanzasRepository";
    private final ApiService apiService;
    private final Context context;

    public FinanzasRepository(Context context) {
        this.context = context.getApplicationContext();
        this.apiService = RetrofitClient.getApiService(context);
    }

    public LiveData<Result<LoginResponse>> login(String email, String password) {
        MutableLiveData<Result<LoginResponse>> result = new MutableLiveData<>();

        LoginRequest request = new LoginRequest(email, password);
        apiService.login(request).enqueue(new Callback<LoginResponse>() {
            @Override
            public void onResponse(Call<LoginResponse> call, Response<LoginResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    LoginResponse loginResponse = response.body();
                    TokenManager.saveToken(context, loginResponse.getToken());
                    result.setValue(Result.success(loginResponse));
                } else {
                    result.setValue(Result.error("Email o contraseña incorrectos"));
                }
            }

            @Override
            public void onFailure(Call<LoginResponse> call, Throwable t) {
                Log.e(TAG, "Error en login", t);
                result.setValue(Result.error("Error de conexión: " + t.getMessage()));
            }
        });

        return result;
    }

    public LiveData<Result<Usuario>> register(String nombre, String email, String password) {
        MutableLiveData<Result<Usuario>> result = new MutableLiveData<>();

        RegistroRequest request = new RegistroRequest(nombre, email, password);
        apiService.register(request).enqueue(new Callback<Usuario>() {
            @Override
            public void onResponse(Call<Usuario> call, Response<Usuario> response) {
                if (response.isSuccessful() && response.body() != null) {
                    Usuario usuario = response.body();
                    TokenManager.saveUserData(context, usuario.getId(), usuario.getNombre(), usuario.getEmail());
                    result.setValue(Result.success(usuario));
                } else {
                    result.setValue(Result.error("Error al registrar usuario"));
                }
            }

            @Override
            public void onFailure(Call<Usuario> call, Throwable t) {
                Log.e(TAG, "Error en registro", t);
                result.setValue(Result.error("Error de conexión: " + t.getMessage()));
            }
        });

        return result;
    }

    public LiveData<Result<List<Categoria>>> getCategorias() {
        MutableLiveData<Result<List<Categoria>>> result = new MutableLiveData<>();

        apiService.getCategorias().enqueue(new Callback<List<Categoria>>() {
            @Override
            public void onResponse(Call<List<Categoria>> call, Response<List<Categoria>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    result.setValue(Result.success(response.body()));
                } else {
                    result.setValue(Result.error("Error al obtener categorías"));
                }
            }

            @Override
            public void onFailure(Call<List<Categoria>> call, Throwable t) {
                Log.e(TAG, "Error al obtener categorías", t);
                result.setValue(Result.error("Error de conexión"));
            }
        });

        return result;
    }

    public LiveData<Result<Transaccion>> crearTransaccion(TransaccionRequest request) {
        MutableLiveData<Result<Transaccion>> result = new MutableLiveData<>();

        apiService.crearTransaccion(request).enqueue(new Callback<Transaccion>() {
            @Override
            public void onResponse(Call<Transaccion> call, Response<Transaccion> response) {
                if (response.isSuccessful() && response.body() != null) {
                    result.setValue(Result.success(response.body()));
                } else {
                    result.setValue(Result.error("Error al crear transacción"));
                }
            }

            @Override
            public void onFailure(Call<Transaccion> call, Throwable t) {
                Log.e(TAG, "Error al crear transacción", t);
                result.setValue(Result.error("Error de conexión"));
            }
        });

        return result;
    }

    public LiveData<Result<List<Transaccion>>> getTransacciones() {
        MutableLiveData<Result<List<Transaccion>>> result = new MutableLiveData<>();

        apiService.getTransacciones().enqueue(new Callback<List<Transaccion>>() {
            @Override
            public void onResponse(Call<List<Transaccion>> call, Response<List<Transaccion>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    result.setValue(Result.success(response.body()));
                } else {
                    result.setValue(Result.error("Error al obtener transacciones"));
                }
            }

            @Override
            public void onFailure(Call<List<Transaccion>> call, Throwable t) {
                Log.e(TAG, "Error al obtener transacciones", t);
                result.setValue(Result.error("Error de conexión"));
            }
        });

        return result;
    }

    public LiveData<Result<ReporteMensual>> getReporteMensual(int anio, int mes) {
        MutableLiveData<Result<ReporteMensual>> result = new MutableLiveData<>();

        apiService.getReporteMensual(anio, mes).enqueue(new Callback<ReporteMensual>() {
            @Override
            public void onResponse(Call<ReporteMensual> call, Response<ReporteMensual> response) {
                if (response.isSuccessful() && response.body() != null) {
                    result.setValue(Result.success(response.body()));
                } else {
                    result.setValue(Result.error("Error al obtener reporte"));
                }
            }

            @Override
            public void onFailure(Call<ReporteMensual> call, Throwable t) {
                Log.e(TAG, "Error al obtener reporte", t);
                result.setValue(Result.error("Error de conexión"));
            }
        });

        return result;
    }

    public static class Result<T> {
        private final T data;
        private final String error;
        private final boolean success;

        private Result(T data, String error, boolean success) {
            this.data = data;
            this.error = error;
            this.success = success;
        }

        public static <T> Result<T> success(T data) {
            return new Result<>(data, null, true);
        }

        public static <T> Result<T> error(String error) {
            return new Result<>(null, error, false);
        }

        public T getData() { return data; }
        public String getError() { return error; }
        public boolean isSuccess() { return success; }
    }
}
