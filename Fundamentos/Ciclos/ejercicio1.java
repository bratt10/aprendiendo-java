
import java.util.Scanner;

public class ejercicio1 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int numero, cuadrado;
        System.out.print("Ingrese un numero: ");
        numero=entrada.nextInt();
        while (numero>=0) {
            cuadrado=(int)Math.pow(numero, 2);
            System.out.println("El numero "+numero+" su cuadrado es de "+cuadrado);
            System.out.print("Ingrese un numero: ");
            numero=entrada.nextInt();
        }
    entrada.close();
    }
    
}
