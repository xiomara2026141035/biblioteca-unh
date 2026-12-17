package pe.edu.unh.biblioteca;

public record Libro(String codigo, String titulo, String autor) {
    public Libro {
        Validar.texto(codigo, "código");
        Validar.texto(titulo, "título");
        Validar.texto(autor, "autor");
    }
}
