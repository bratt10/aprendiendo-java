import java.util.Scanner;

public class matriz6 {
    public static void main(String[] args) {
        Scanner entrada=new Scanner(System.in);
        int cantidadN, cantidadM, filas, columnas;
        int matriz [] [];
        System.out.print("Ingrese la cantidad de tamaño N de la matriz: ");
        cantidadN=entrada.nextInt();
        System.out.print("Ingrese la cantidad de tamaño M de la matriz:  ");
        cantidadM=entrada.nextInt();   
        matriz= new int [cantidadN][cantidadM];
        for(int i=0;i<cantidadN;i++){
            for(int j=0;j<cantidadM;j++){
                System.out.print("Ingrese la matriz["+i+"]["+j+"]: ");
                matriz[i][j]=entrada.nextInt();
            }
        System.out.println("");
        }
        for(int i=0;i<cantidadN;i++){
            for(int j=0;j<cantidadM;j++){
                System.out.print(matriz[i][j]);  
            }
            System.out.println("");
        }
        System.out.println("**SUMAS**");
        System.out.println("SUMA DE LAS FILAS");
        for(int i=0;i<cantidadN;i++){
            filas=0;
            for(int j=0;j<cantidadM;j++){
                filas+=matriz[i][j];
            }
            System.out.println("\nLa suma de la fila["+i+"] es: "+filas);

        }
        System.out.println("SUMA DE COLUMNAS");
        System.out.println("");
        for(int j=0;j<cantidadM;j++){
            columnas=0;
            for(int i=0;i<cantidadN;i++){
                columnas+=matriz[i][j];
            }
            System.out.println("\nLa suma de la columna["+j+"] es: "+columnas);
        }

    entrada.close();
    }
} 
