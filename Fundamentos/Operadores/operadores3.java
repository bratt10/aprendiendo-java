
import java.util.Scanner;

public class operadores3 {
    public static void main(String[] args) {
    Scanner entrada = new Scanner(System.in);
        
    System.out.println("*** Calcular cuadrado de una suma ***");
    
    int numer1, numero2, solucion;
        
    System.out.print("Ingrese numero 1: ");
    numer1= entrada.nextInt();
       
    System.out.print("Ingrese numero 2: ");
    numero2= entrada.nextInt();
        
    System.out.println( "("+numer1+"+"+numero2+")2");
    
    System.out.println("Solucion");
    
    solucion=((numer1*numer1) + (numero2*numero2))+2*(numer1*numero2);
    System.out.println("La solucion es:"+ solucion);
    
    entrada.close();
    }
}
