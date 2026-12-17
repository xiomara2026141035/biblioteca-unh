package pe.edu.unh.biblioteca;

final class Validar {
    private Validar() {
    }

    static void texto(String valor, String campo) {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException("El campo " + campo + " es obligatorio");
        }
    }
}
