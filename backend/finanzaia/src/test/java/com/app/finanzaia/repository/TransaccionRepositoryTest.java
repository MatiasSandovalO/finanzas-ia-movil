package com.app.finanzaia.repository;

import com.app.finanzaia.model.Categoria;
import com.app.finanzaia.model.Transaccion;
import com.app.finanzaia.model.Usuario;
import com.app.finanzaia.model.enums.TipoTransaccion;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class TransaccionRepositoryTest {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private TransaccionRepository transaccionRepository;

    private Usuario usuario;
    private Categoria categoria;

    @BeforeEach
    void setUp() {
        usuario = Usuario.builder()
                .nombre("Test User")
                .email("test@example.com")
                .password("password")
                .activo(true)
                .build();
        entityManager.persist(usuario);

        categoria = Categoria.builder()
                .nombre("Test Categoria")
                .tipoTransaccion(TipoTransaccion.GASTO)
                .build();
        entityManager.persist(categoria);

        entityManager.flush();
    }

    @Test
    void debeEncontrarTransaccionesPorUsuario() {
        Transaccion transaccion = Transaccion.builder()
                .usuario(usuario)
                .categoria(categoria)
                .monto(new BigDecimal("100.00"))
                .tipo(TipoTransaccion.GASTO)
                .fecha(LocalDate.now())
                .build();

        entityManager.persist(transaccion);
        entityManager.flush();

        List<Transaccion> resultado = transaccionRepository.findByUsuarioIdOrderByFechaDesc(usuario.getId());

        assertFalse(resultado.isEmpty());
        assertEquals(1, resultado.size());
        assertEquals(new BigDecimal("100.00"), resultado.get(0).getMonto());
    }

    @Test
    void debeSumarMontosPorTipo() {
        Transaccion t1 = Transaccion.builder()
                .usuario(usuario)
                .categoria(categoria)
                .monto(new BigDecimal("100.00"))
                .tipo(TipoTransaccion.GASTO)
                .fecha(LocalDate.now())
                .build();

        Transaccion t2 = Transaccion.builder()
                .usuario(usuario)
                .categoria(categoria)
                .monto(new BigDecimal("50.00"))
                .tipo(TipoTransaccion.GASTO)
                .fecha(LocalDate.now())
                .build();

        entityManager.persist(t1);
        entityManager.persist(t2);
        entityManager.flush();

        BigDecimal total = transaccionRepository.sumMontoByUsuarioAndTipoAndFechaBetween(
                usuario.getId(),
                TipoTransaccion.GASTO,
                LocalDate.now().minusDays(1),
                LocalDate.now().plusDays(1)
        );

        assertEquals(new BigDecimal("150.00"), total);
    }
}
