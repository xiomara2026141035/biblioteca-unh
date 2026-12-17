package pe.edu.unh.biblioteca;

public record Usuario(String id, String nombre) {
    public Usuario {
        Validar.texto(id, "id");
        Validar.texto(nombre, "nombre");
    }
}
