package com.finanzas.app.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import com.finanzas.app.model.Transaccion;
import com.finanzas.app.model.TransaccionRequest;
import com.finanzas.app.repository.FinanzasRepository;
import java.util.List;

public class TransaccionViewModel extends AndroidViewModel {

    private final FinanzasRepository repository;

    public TransaccionViewModel(@NonNull Application application) {
        super(application);
        this.repository = new FinanzasRepository(application);
    }

    public LiveData<FinanzasRepository.Result<List<Transaccion>>> getTransacciones() {
        return repository.getTransacciones();
    }

    public LiveData<FinanzasRepository.Result<Transaccion>> crearTransaccion(TransaccionRequest request) {
        return repository.crearTransaccion(request);
    }
}
