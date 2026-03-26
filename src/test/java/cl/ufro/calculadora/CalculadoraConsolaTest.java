package cl.ufro.calculadora;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CalculadoraConsolaTest {

    @Test
    void deberiaSumarDosNumeros() {
        assertEquals(8.0, CalculadoraConsola.calcularResultado(5.0, 3.0, "+"));
    }

    @Test
    void deberiaRestarDosNumeros() {
        assertEquals(2.0, CalculadoraConsola.calcularResultado(5.0, 3.0, "-"));
    }

    @Test
    void deberiaMultiplicarDosNumeros() {
        assertEquals(15.0, CalculadoraConsola.calcularResultado(5.0, 3.0, "*"));
    }

    @Test
    void deberiaDividirDosNumeros() {
        assertEquals(2.0, CalculadoraConsola.calcularResultado(6.0, 3.0, "/"));
    }

    @Test
    void deberiaLanzarErrorCuandoLaDivisionEsPorCero() {
        ArithmeticException exception = assertThrows(
                ArithmeticException.class,
                () -> CalculadoraConsola.validarDivision("/", 0.0)
        );

        assertEquals("No es posible dividir por cero.", exception.getMessage());
    }

    @Test
    void deberiaLanzarErrorCuandoLaOperacionEsInvalida() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> CalculadoraConsola.calcularResultado(5.0, 3.0, "%")
        );

        assertEquals("La operacion '%' no esta soportada.", exception.getMessage());
    }

    @Test
    void deberiaValidarSiUnaOperacionEsPermitida() {
        assertTrue(CalculadoraConsola.esOperacionValida("+"));
        assertFalse(CalculadoraConsola.esOperacionValida("%"));
    }

    @Test
    void deberiaAceptarUnaOperacionValidaSinExcepcion() {
        assertDoesNotThrow(() -> CalculadoraConsola.validarOperacion("*"));
    }

    @Test
    void deberiaLanzarErrorCuandoLaValidacionDeOperacionFalla() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> CalculadoraConsola.validarOperacion("x")
        );

        assertEquals("Debe ingresar una operacion valida.", exception.getMessage());
    }
}
