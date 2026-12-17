package pe.edu.unh.biblioteca;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Registra libros y usuarios, y controla préstamos y devoluciones. */
public class Biblioteca {
    private final Map<String, Libro> libros = new LinkedHashMap<>();
    private final Map<String, Usuario> usuarios = new HashMap<>();
    /** Código del libro prestado -> id del usuario. */
    private final Map<String, String> prestamos = new HashMap<>();

    public void registrarLibro(Libro libro) {
        if (libros.putIfAbsent(libro.codigo(), libro) != null) {
            throw new IllegalStateException("Ya existe un libro con el código " + libro.codigo());
        }
    }

    public void registrarUsuario(Usuario usuario) {
        if (usuarios.putIfAbsent(usuario.id(), usuario) != null) {
            throw new IllegalStateException("Ya existe un usuario con el id " + usuario.id());
        }
    }

    public void prestar(String codigo, String idUsuario) {
        exigirLibro(codigo);
        if (!usuarios.containsKey(idUsuario)) {
            throw new IllegalArgumentException("Usuario no registrado: " + idUsuario);
        }
        if (prestamos.putIfAbsent(codigo, idUsuario) != null) {
            throw new IllegalStateException("El libro ya está prestado");
        }
    }

    public void devolver(String codigo) {
        exigirLibro(codigo);
        if (prestamos.remove(codigo) == null) {
            throw new IllegalStateException("El libro no estaba prestado");
        }
    }

    public List<Libro> disponibles() {
        return libros.values().stream()
                .filter(l -> !prestamos.containsKey(l.codigo()))
                .toList();
    }

    private void exigirLibro(String codigo) {
        if (!libros.containsKey(codigo)) {
            throw new IllegalArgumentException("Libro no registrado: " + codigo);
        }
    }
}
