package com.apdex;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ApdexTest {

    private Apdex apdex;

    @BeforeEach
    void setUp() {
        apdex = new Apdex();
    }

    // Excelente: 0.94 - 1 (exemplo adicional)
    @Test
    void validarApdexExcelente_limitesInclusivos() {
        float inferior = apdex.calcularApdex(94, 0, 100); // 0.94
        float superior = apdex.calcularApdex(100, 0, 100); // 1.00
        assertEquals(0.94f, inferior, 0.001);
        assertEquals(1.00f, superior, 0.001);
    }

    // Bom: 0.85 - 0.93
    @Test
    void validarApdexBom_limitesInclusivos() {
        float inferior = apdex.calcularApdex(85, 0, 100); // 0.85
        float superior = apdex.calcularApdex(93, 0, 100); // 0.93
        assertEquals(0.85f, inferior, 0.001);
        assertEquals(0.93f, superior, 0.001);
    }

    // Razoável: 0.70 - 0.84
    @Test
    void validarApdexRazoavel_limitesInclusivos() {
        float inferior = apdex.calcularApdex(70, 0, 100); // 0.70
        float superior = apdex.calcularApdex(84, 0, 100); // 0.84
        assertEquals(0.70f, inferior, 0.001);
        assertEquals(0.84f, superior, 0.001);
    }

    // Ruim: 0.50 - 0.69
    @Test
    void validarApdexRuim_limitesInclusivos() {
        float inferior = apdex.calcularApdex(50, 0, 100); // 0.50
        float superior = apdex.calcularApdex(69, 0, 100); // 0.69
        assertEquals(0.50f, inferior, 0.001);
        assertEquals(0.69f, superior, 0.001);
    }

    // Inaceitável: 0.0 - 0.49
    @Test
    void validarApdexInaceitavel_limitesInclusivos() {
        float inferior = apdex.calcularApdex(0, 0, 100);  // 0.00
        float superior = apdex.calcularApdex(49, 0, 100); // 0.49
        assertEquals(0.00f, inferior, 0.001);
        assertEquals(0.49f, superior, 0.001);
    }

    // Cenários extras úteis
    @Test
    void deveRetornarZeroQuandoTotalForZero() {
        float score = apdex.calcularApdex(10, 5, 0);
        assertEquals(0.0f, score, 0.001);
    }

    @Test
    void deveCalcularComToleradas() {
        // 80 satisfeitas + 10 toleradas => (80 + 0.5*10)/100 = 0.85 (limite inferior de "Bom")
        float score = apdex.calcularApdex(80, 10, 100);
        assertEquals(0.85f, score, 0.001);
    }
}
