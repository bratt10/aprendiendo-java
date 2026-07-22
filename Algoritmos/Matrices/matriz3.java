
import java.util.Scanner;

public class matriz3 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int matriz[][], nfilas, ncolumnas;
        boolean simetrica = true;
        System.out.print("Ingrese el numero de filas: ");
        nfilas = entrada.nextInt();
        System.out.print("Ingrese el numero de columnas: ");
        ncolumnas = entrada.nextInt();
        entrada.nextLine();
        matriz = new int[nfilas][ncolumnas];
        for (int i = 0; i < nfilas; i++) {
            for (int j = 0; j < ncolumnas; j++) {
                System.out.print("Ingrese numeros de la matriz Fila=[" + i + "] Columna=[" + j + "]: ");
                matriz[i][j] = entrada.nextInt();
            }
            System.out.println(" ");
        }
        for (int i = 0; i < nfilas; i++) {
            for (int j = 0; j < ncolumnas; j++) {
                System.out.print(matriz[i][j] + "");
            }
            System.out.println();
        }

        if (nfilas == ncolumnas) {
            for (int i = 0; i < nfilas && simetrica; i++) {
                for (int j = 0; j < ncolumnas; j++) {
                    if (matriz[i][j] != matriz[j][i]) {
                        simetrica = false;
                        break;  
                    }
                }
            }

            if (simetrica) {
                System.out.println("\nLa matriz es simetrica");
            } else {
                System.out.println("\nLa matriz no es simetrica");
            }

        } else {
            System.out.println("\nLa matriz no es simetrica");
        }
    entrada.close();
    }
}


