package com.finanzas.app.database;

import androidx.lifecycle.LiveData;
import androidx.room.*;
import java.util.List;

@Dao
public interface TransaccionDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(TransaccionEntity transaccion);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertAll(List<TransaccionEntity> transacciones);

    @Update
    void update(TransaccionEntity transaccion);

    @Delete
    void delete(TransaccionEntity transaccion);

    @Query("SELECT * FROM transacciones ORDER BY fecha DESC")
    LiveData<List<TransaccionEntity>> getAll();

    @Query("SELECT * FROM transacciones WHERE id = :id")
    TransaccionEntity getById(Long id);

    @Query("SELECT * FROM transacciones WHERE sincronizado = 0")
    List<TransaccionEntity> getNoSincronizadas();

    @Query("SELECT * FROM transacciones WHERE tipo = :tipo ORDER BY fecha DESC")
    LiveData<List<TransaccionEntity>> getByTipo(String tipo);

    @Query("SELECT * FROM transacciones WHERE fecha BETWEEN :fechaInicio AND :fechaFin ORDER BY fecha DESC")
    LiveData<List<TransaccionEntity>> getByRangoFechas(String fechaInicio, String fechaFin);

    @Query("DELETE FROM transacciones")
    void deleteAll();
}
