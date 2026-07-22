
import java.util.Scanner;

public class ejercicio13 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        String contraseña = "ellanomeama", contraseña2;
        int intentos = 3;
        boolean acceso = false;

        while (intentos > 0) {
            System.out.print("Ingrese la contraseña: ");
            contraseña2 = entrada.nextLine();

            if (contraseña2.equals(contraseña)) {
                acceso = true;
                break;
            } else {
                intentos--;
                if (intentos > 0) {
                    System.out.println("Contraseña incorrecta. Intentos restantes: " + intentos);
                }
            }
        }

        if (acceso) {
            System.out.println("Acceso concedido.");
        } else {
            System.out.println("Cuenta bloqueada.");
        }
    entrada.close();
    }
}


