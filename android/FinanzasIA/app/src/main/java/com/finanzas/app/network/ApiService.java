package com.finanzas.app.network;

import com.finanzas.app.model.*;
import java.util.List;
import retrofit2.Call;
import retrofit2.http.*;

public interface ApiService {

    @POST("api/auth/register")
    Call<Usuario> register(@Body RegistroRequest request);

    @POST("api/auth/login")
    Call<LoginResponse> login(@Body LoginRequest request);

    @GET("api/auth/profile")
    Call<Usuario> getProfile();

    @GET("api/categorias")
    Call<List<Categoria>> getCategorias();

    @GET("api/categorias/tipo/{tipo}")
    Call<List<Categoria>> getCategoriasPorTipo(@Path("tipo") String tipo);

    @POST("api/transactions")
    Call<Transaccion> crearTransaccion(@Body TransaccionRequest request);

    @GET("api/transactions")
    Call<List<Transaccion>> getTransacciones();

    @GET("api/transactions")
    Call<List<Transaccion>> getTransaccionesPorFecha(
            @Query("fechaInicio") String fechaInicio,
            @Query("fechaFin") String fechaFin
    );

    @GET("api/transactions/{id}")
    Call<Transaccion> getTransaccion(@Path("id") Long id);

    @PUT("api/transactions/{id}")
    Call<Transaccion> actualizarTransaccion(
            @Path("id") Long id,
            @Body TransaccionRequest request
    );

    @DELETE("api/transactions/{id}")
    Call<Void> eliminarTransaccion(@Path("id") Long id);

    @GET("api/reports/monthly-summary")
    Call<ReporteMensual> getReporteMensual(
            @Query("anio") int anio,
            @Query("mes") int mes
    );
}
