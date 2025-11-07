package com.finanzas.app.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import com.finanzas.app.model.LoginResponse;
import com.finanzas.app.model.Usuario;
import com.finanzas.app.repository.FinanzasRepository;

public class AuthViewModel extends AndroidViewModel {

    private final FinanzasRepository repository;

    public AuthViewModel(@NonNull Application application) {
        super(application);
        this.repository = new FinanzasRepository(application);
    }

    public LiveData<FinanzasRepository.Result<LoginResponse>> login(String email, String password) {
        return repository.login(email, password);
    }

    public LiveData<FinanzasRepository.Result<Usuario>> register(String nombre, String email, String password) {
        return repository.register(nombre, email, password);
    }
}
