
import java.util.Scanner;

public class ejercicio8 {
    public static void main(String[] args) {
        int [] numero = new int [10];
        Scanner entrada = new Scanner(System.in);
        for(int i=0; i<10;i++){
            System.out.print((i+1)+". Ingrese un numero: ");
            numero[i]=entrada.nextInt();
        }
        int ultimo = numero[9];
        for(int i=9;i>0;i--){
            numero[i]=numero[i-1];            
        }
        numero[0]=ultimo;
        System.out.println("NUEVO ARREGLO");
        for(int i=0;i<10;i++){
            System.out.print(numero[i]+" ");
        }

    entrada.close();
    }
    
}
