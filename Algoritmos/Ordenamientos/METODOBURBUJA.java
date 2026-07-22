
import java.util.Scanner;

import javax.swing.JOptionPane;

public class METODOBURBUJA {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int arreglo [],elementos,aux;
        elementos=Integer.parseInt(JOptionPane.showInputDialog("Ingrese cantidad de elementos del arreglo: "));
        
        arreglo=new int [elementos];
        for(int i=0;i<elementos;i++){
            System.out.print((i+1)+". Ingrese un numero: ");
            arreglo[i]=entrada.nextInt();
        }
        //metodo burbuja
        for(int i=0;i<elementos-1;i++){
            for(int j=0;j<elementos-1;j++){
                if (arreglo[j]>arreglo[j+1]) {
                    aux = arreglo[j];
                    arreglo[j]=arreglo[j+1];
                    arreglo[j+1]=aux;

                }
            }
        }
        System.out.println("ORDENAMIENTO");
        for(int i=0;i<elementos;i++){
            System.out.print(arreglo[i]+" ");
        }

        System.out.println("\nForma decreciente");
        for(int i=(elementos-1);i>=0;i--){
            System.out.print(arreglo[i]+" ");
        }
    entrada.close();
    }
}
