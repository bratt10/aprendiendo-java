package POO.EJERCICIOS;
import java.util.Scanner;

class ejercicio2 {
    private int x; // fila
    private int y; // columna

    public ejercicio2(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void mover(String direccion) {
        switch (direccion) {
            case "ARRIBA":
                x--;
                break;
            case "ABAJO":
                x++;
                break;
            case "IZQUIERDA":
                y--;
                break;
            case "DERECHA":
                y++;
                break;
            default:
                System.out.println("Dirección no válida.");
        }
    }

    public void mostrarPosicion(String direccion) {
        System.out.println("Te moviste " + direccion);
        System.out.println("Nueva posición: (" + x + ", " + y + ")");
    }

    public boolean estaDentroDeLimites(int filas, int columnas) {
        return x >= 0 && x < filas && y >= 0 && y < columnas;
    }
}

public class MovimientoTableroPOO {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ejercicio2 objeto = new ejercicio2(2, 3); // posición inicial
        int filas = 5, columnas = 5; // tamaño del tablero

        while (true) {
            System.out.print("Ingresa dirección (ARRIBA, ABAJO, IZQUIERDA, DERECHA o SALIR): ");
            String direccion = scanner.nextLine().toUpperCase();

            if (direccion.equals("SALIR")) {
                System.out.println("Programa finalizado.");
                break;
            }

            objeto.mover(direccion);

            if (!objeto.estaDentroDeLimites(filas, columnas)) {
                System.out.println("¡Te saliste del tablero!");
                break;
            }

            objeto.mostrarPosicion(direccion);
        }

        scanner.close();
    }
}
