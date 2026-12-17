package pe.edu.unh.biblioteca;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();
        Scanner in = new Scanner(System.in);
        while (true) {
            System.out.println("\n1) Registrar libro  2) Registrar usuario  3) Prestar");
            System.out.println("4) Devolver         5) Ver disponibles    0) Salir");
            String opcion = leer(in, "Opción");
            try {
                switch (opcion) {
                    case "1" -> biblioteca.registrarLibro(
                            new Libro(leer(in, "Código"), leer(in, "Título"), leer(in, "Autor")));
                    case "2" -> biblioteca.registrarUsuario(
                            new Usuario(leer(in, "Id"), leer(in, "Nombre")));
                    case "3" -> biblioteca.prestar(leer(in, "Código del libro"), leer(in, "Id del usuario"));
                    case "4" -> biblioteca.devolver(leer(in, "Código del libro"));
                    case "5" -> biblioteca.disponibles().forEach(
                            l -> System.out.println(l.codigo() + " - " + l.titulo() + " (" + l.autor() + ")"));
                    case "0" -> {
                        return;
                    }
                    default -> System.out.println("Opción no válida");
                }
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static String leer(Scanner in, String etiqueta) {
        System.out.print(etiqueta + ": ");
        return in.hasNextLine() ? in.nextLine().trim() : "0";
    }
}
