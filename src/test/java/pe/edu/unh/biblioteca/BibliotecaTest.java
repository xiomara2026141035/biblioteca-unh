package pe.edu.unh.biblioteca;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class BibliotecaTest {
    private Biblioteca biblioteca;

    @BeforeEach
    void preparar() {
        biblioteca = new Biblioteca();
        biblioteca.registrarLibro(new Libro("L1", "Pro Git", "Chacon y Straub"));
        biblioteca.registrarUsuario(new Usuario("U1", "Ana"));
    }

    @Test
    void prestarQuitaElLibroDeDisponibles() {
        biblioteca.prestar("L1", "U1");
        assertEquals(0, biblioteca.disponibles().size());
    }

    @Test
    void devolverLoVuelveDisponible() {
        biblioteca.prestar("L1", "U1");
        biblioteca.devolver("L1");
        assertEquals(1, biblioteca.disponibles().size());
    }

    @Test
    void noSePrestaDosVeces() {
        biblioteca.prestar("L1", "U1");
        assertThrows(IllegalStateException.class, () -> biblioteca.prestar("L1", "U1"));
    }

    @Test
    void rechazaDatosInvalidos() {
        assertThrows(IllegalArgumentException.class, () -> biblioteca.prestar("L1", "X"));
        assertThrows(IllegalArgumentException.class, () -> biblioteca.prestar("X", "U1"));
        assertThrows(IllegalArgumentException.class, () -> new Libro("", "t", "a"));
    }

    @Test
    void noAdmiteDuplicadosNiDevolucionSinPrestamo() {
        assertThrows(IllegalStateException.class,
                () -> biblioteca.registrarLibro(new Libro("L1", "Otro", "Otro")));
        assertThrows(IllegalStateException.class,
                () -> biblioteca.registrarUsuario(new Usuario("U1", "Otra")));
        assertThrows(IllegalStateException.class, () -> biblioteca.devolver("L1"));
    }
}
