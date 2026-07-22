import java.util.Scanner;
public class ejercicio2 {
    public static void main(String[] args) {
        Scanner entrada =new Scanner(System.in);
        int [] numeros=new int[5];
        System.out.println("Pedir los numeros");
        for(int i=0;i<5;i++){
            System.out.print((i+1)+" Ingrese un numero: ");
            numeros[i]=entrada.nextInt();
        }
        System.out.println("Imprimir los numeros");
        for(int i=5;i>0;i--){
            System.out.println("Numero: "+i);
        }
    entrada.close();
    }
    
}
