package com.app.finanzaia.controller;

import com.app.finanzaia.dto.request.TransaccionDTO;
import com.app.finanzaia.dto.response.TransaccionResponse;
import com.app.finanzaia.model.enums.TipoTransaccion;
import com.app.finanzaia.service.TransaccionService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.doNothing;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@WithMockUser(username = "test@example.com")
class TransaccionControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private TransaccionService transaccionService;

    @Test
    void debeCrearTransaccionExitosamente() throws Exception {
        TransaccionDTO dto = new TransaccionDTO();
        dto.setMonto(new BigDecimal("15000"));
        dto.setCategoriaId(1L);
        dto.setTipo(TipoTransaccion.GASTO);
        dto.setFecha(LocalDate.now());
        dto.setDescripcion("Test");
        dto.setComercio("Test Store");

        TransaccionResponse response = TransaccionResponse.builder()
                .id(1L)
                .monto(new BigDecimal("15000"))
                .tipo(TipoTransaccion.GASTO)
                .fecha(LocalDate.now())
                .categoriaNombre("Alimentación")
                .categoriaColor("#FF6B6B")
                .categoriaIcono("food")
                .build();

        when(transaccionService.crear(any(TransaccionDTO.class))).thenReturn(response);

        mockMvc.perform(post("/api/transactions")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.monto").value(15000))
                .andExpect(jsonPath("$.categoriaNombre").value("Alimentación"));
    }

    @Test
    void debeListarTransacciones() throws Exception {
        List<TransaccionResponse> transacciones = Arrays.asList(
                TransaccionResponse.builder()
                        .id(1L)
                        .monto(new BigDecimal("100"))
                        .tipo(TipoTransaccion.GASTO)
                        .fecha(LocalDate.now())
                        .build()
        );

        when(transaccionService.listarPorUsuario(any(), any(), any())).thenReturn(transacciones);

        mockMvc.perform(get("/api/transactions"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].monto").value(100));
    }

    @Test
    void debeObtenerTransaccionPorId() throws Exception {
        TransaccionResponse response = TransaccionResponse.builder()
                .id(1L)
                .monto(new BigDecimal("100"))
                .tipo(TipoTransaccion.GASTO)
                .build();

        when(transaccionService.obtenerPorId(1L)).thenReturn(response);

        mockMvc.perform(get("/api/transactions/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    void debeEliminarTransaccion() throws Exception {
        doNothing().when(transaccionService).eliminar(1L);

        mockMvc.perform(delete("/api/transactions/1")
                        .with(csrf()))
                .andExpect(status().isNoContent());
    }
}
