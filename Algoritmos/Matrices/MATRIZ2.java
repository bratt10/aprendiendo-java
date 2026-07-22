
import java.util.Scanner;

public class MATRIZ2 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int matriz[][],nfilas,ncolas;
        System.out.print("Ingrese el numero de filas: ");
        nfilas=entrada.nextInt();
        entrada.nextLine();
        System.out.print("Ingrese el numero de columnas: ");
        ncolas=entrada.nextInt();
        matriz=new int [nfilas][ncolas];
        System.out.println("DIGITE MATRIZ");
        for(int i=0; i<nfilas;i++){
            for(int j=0;j<ncolas;j++){
                System.out.print("Ingrese matriz "+"["+i+"]"+"["+j+"] : ");
                matriz[i][j]=entrada.nextInt();

            }
        }
        System.out.println("LA MATRIZ ES");
        for(int i=0; i<nfilas;i++){
            for(int j=0;j<ncolas;j++){
                System.out.print(matriz[i] [j]);
            }
            System.out.println(" ");
        
    }
entrada.close();
}
}

