
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Biblioteca miBiblioteca = new Biblioteca();
        int opcionPrincipal;

        System.out.println("=== SISTEMA DE GESTIÓN DE BIBLIOTECA ===");

        do {
            System.out.println("\n--- MENÚ PRINCIPAL ---");
            System.out.println("1. Ver materiales disponibles");
            System.out.println("2. Ver usuarios registrados");
            System.out.println("3. Agregar nuevo material");
            System.out.println("4. Registrar préstamo");
            System.out.println("5. Registrar devolución");
            System.out.println("6. Mostrar recordatorios de devolución");
            System.out.println("7. Mostrar estado general");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            opcionPrincipal = Integer.parseInt(scanner.nextLine());

            switch (opcionPrincipal) {
                case 1:
                    System.out.println("\n--- MATERIALES DISPONIBLES ---");
                    miBiblioteca.mostrarEstado();
                    break;

                case 2:
                    System.out.println("\n--- USUARIOS REGISTRADOS ---");
                    miBiblioteca.mostrarEstado();
                    break;

                case 3:
                    System.out.println("\n--- AGREGAR NUEVO MATERIAL ---");
                    System.out.print("Tipo de material (libro, revista, pelicula, articulo): ");
                    String tipo = scanner.nextLine().toLowerCase();
                    System.out.print("Título: ");
                    String titulo = scanner.nextLine();
                    System.out.print("Código numérico: ");
                    int codigo = Integer.parseInt(scanner.nextLine());

                    switch (tipo) {
                        case "libro":
                            System.out.print("Autor: ");
                            String autor = scanner.nextLine();
                            miBiblioteca.agregarMaterial(new Libro(titulo, autor, codigo, false));
                            break;
                        case "revista":
                            miBiblioteca.agregarMaterial(new Revista(titulo, codigo));
                            break;
                        case "pelicula":
                            System.out.print("Director: ");
                            String director = scanner.nextLine();
                            System.out.print("Duración en minutos: ");
                            int duracion = Integer.parseInt(scanner.nextLine());
                            System.out.print("Género: ");
                            String genero = scanner.nextLine();
                            miBiblioteca.agregarMaterial(new Pelicula(titulo, codigo, director, duracion, genero));
                            break;
                        case "articulo":
                            miBiblioteca.agregarMaterial(new Articulo(titulo, codigo));
                            break;
                        default:
                            System.out.println("Tipo de material no válido.");
                    }
                    break;

                case 4:
                    System.out.println("\n--- REGISTRAR PRÉSTAMO ---");
                    System.out.print("ID del usuario: ");
                    String idPrestamo = scanner.nextLine();
                    System.out.print("Código del material: ");
                    int codPrestamo = scanner.nextInt();
                    scanner.nextLine();
                    miBiblioteca.prestarMaterial(idPrestamo, codPrestamo);
                    break;

                case 5:
                    System.out.println("\n--- REGISTRAR DEVOLUCIÓN ---");
                    System.out.print("ID del usuario: ");
                    String idDevolucion = scanner.nextLine();
                    System.out.print("Código del material: ");
                    int codDevolucion = Integer.parseInt(scanner.nextLine());
                    miBiblioteca.devolverMaterial(idDevolucion, codDevolucion);
                    break;

                case 6:
                    miBiblioteca.verificarRecordatorios();
                    break;

                case 7:
                    miBiblioteca.mostrarEstado();
                    break;

                case 0:
                    System.out.println("Gracias por usar el sistema. ¡Hasta luego!");
                    break;

                default:
                    System.out.println("Opción inválida.");
                    break;
            }

            if (opcionPrincipal == 2) {
                System.out.println("\n¿Desea registrar un nuevo usuario? (s/n)");
                if (scanner.nextLine().equalsIgnoreCase("s")) {
                    System.out.print("Nombre: ");
                    String nombre = scanner.nextLine();
                    System.out.print("ID: ");
                    String id = scanner.nextLine();
                    System.out.print("Tipo (aprendiz/docente/administrativo): ");
                    String tipoUsuario = scanner.nextLine();
                    miBiblioteca.registrarUsuario(nombre, id, tipoUsuario);
                }
            }

        } while (opcionPrincipal != 0);

        scanner.close();
    }
}
