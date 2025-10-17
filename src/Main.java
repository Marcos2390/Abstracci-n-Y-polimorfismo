import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Musica cancion1 = new Clasica("Claro de Luna", "Beethoven");
        Musica cancion2 = new Pop("Shape of You", "Ed Sheeran");
        Musica cancion3 = new Rock("Bohemian Rhapsody", "Queen");

        Musica seleccionada = null;

        while (seleccionada == null) {
            System.out.println("=== Reproductor de música ===");
            System.out.println("Elige el tipo de música a reproducir:");
            System.out.println("1. Clásica");
            System.out.println("2. Pop");
            System.out.println("3. Rock");
            System.out.print("Opción: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Entrada no válida. Introduce un número entre 1 y 3.");
                scanner.next();
                continue;
            }

            int opcion = scanner.nextInt();
            switch (opcion) {
                case 1:
                    seleccionada = cancion1;
                    break;
                case 2:
                    seleccionada = cancion2;
                    break;
                case 3:
                    seleccionada = cancion3;
                    break;
                default:
                    System.out.println("Opción no válida, intenta nuevamente.");
            }
        }

        while (true) {
            System.out.println("¿Qué desea hacer?");
            System.out.println("1. Reproducir");
            System.out.println("2. Detener");
            System.out.print("Opción: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Entrada no válida. Introduce un número entre 1 y 3.");
                scanner.next();
                continue;
            }

            int accion = scanner.nextInt();
            switch (accion) {
                case 1:
                    seleccionada.reproducir();
                    scanner.close();
                    return;
                case 2:
                    seleccionada.detener();
                    scanner.close();
                    return;
                default:
                    System.out.println("Opción no válida. Intente de nuevo.");
            }
        }
    }
}