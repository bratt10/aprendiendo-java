
import java.util.Scanner;

public class practica2 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int numero;
        System.out.print("Ingrese un numero entre 0 y 10: ");
        numero=entrada.nextInt();
        if (numero>=0 && numero<=10) {
            for(int i=0;i<=10;i++){
                int suma=numero+i;
                System.out.println(numero+"+"+i+"="+(suma));
            }
        }
        else{
            System.out.println("NUMERO FUERA DE RANGO");

        }
            
        
    entrada.close();
    }
    
}
