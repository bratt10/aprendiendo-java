
import java.util.Scanner;

public class ejercicio12 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int [] numero = new int[10];
        int numeron;
        boolean creciente=true;
        do {
            System.out.println("PEDIR NÚMEROS");
            for (int i = 0; i < 10; i++) {
                System.out.print((i + 1) + ". Ingrese un número: ");
                numero[i] = entrada.nextInt();
            }
            for (int i = 0; i < 9; i++) {
                if (numero[i] < numero[i + 1]) {
                    creciente = true; 
                }
                if (numero[i] > numero[i + 1]) {
                    creciente = false;
                    break;
                }
                
                }
                if (creciente==false) {
                    System.out.println("El arreglo esta desordenado, digite nuevamente ");                
                }
            }  while(creciente==false);
            System.out.print("Ingrese numero que va buscar: ");
            numeron=entrada.nextInt();
            //buscar numero
            int i=0;
            while (i<10 && numero[i]<numeron) {
                i++;
            }
            if (i==10) {
                System.out.println("NO SE ENCONTRO EL NUMERO");                
            }
            else{
                if (numero[i]==numeron) {
                    System.out.println("Numero encontrado en la posicion: "+i);
                }
                else{
                    System.out.println("Numero no encontrado");
                }
            }
        entrada.close();
        }
        

    
}
