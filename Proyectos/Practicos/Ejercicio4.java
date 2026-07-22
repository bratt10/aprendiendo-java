
import java.util.ArrayList;
import java.util.Scanner;

public class Ejercicio4 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        ArrayList<Integer>numeros= new ArrayList<>();
        int numero;
        int cantidad;
        int suma=0;
        System.out.print("Cuantos numero va ingresar: ");
        cantidad = entrada.nextInt();
        for (int i = 0; i<cantidad; i++) {
            System.out.print("Ingrese numero: ");
            numero=entrada.nextInt();
            suma+=numero;
            numeros.add(numero);
        }
        for (int n : numeros) {
        System.out.print("["+n+""+"]");
        }
        System.out.println("|La suma es: "+suma);
        
        
    entrada.close();
    }
}
