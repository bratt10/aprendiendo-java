
import java.util.Scanner;

public class ejer1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int contar = 0;
        int contadorArchivos = 0;

        System.out.print("¿Cuántos archivos hay? ");
        int archivo = sc.nextInt();

        for (int i = 1; i <= archivo; i++) {
            System.out.print("¿Cuántas líneas hay en cada archivo? ");
            int lineas = sc.nextInt();

            if (lineas <= 500) {
                contadorArchivos++;
                contar += lineas; 

                if (contar >= 500) {
                    System.out.println("Ha alcanzado el máximo de líneas");
                    break;
                }
            }
        }

        System.out.print("Ya se leyeron los archivos = " + contadorArchivos);
        sc.close();
    }
}
