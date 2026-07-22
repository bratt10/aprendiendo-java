
import java.util.Scanner;

public class ejercicio16parte2 {
    public static void main(String[] args) {
        Scanner entrada =new Scanner(System.in);
        int numero;
        System.out.print("Ingrese un numero entre 0 y 10 para tabla de multiplicacion: ");
        numero=entrada.nextInt();
        if (numero<0 || numero>10) {
            System.out.println("numero ingresado fuera de rango");   
        }
        else{
            for(int i=0; i<=10;i++){
                System.out.println(numero+"X"+i+"="+numero*i);
            }
        }
    entrada.close();
    }
    
}
