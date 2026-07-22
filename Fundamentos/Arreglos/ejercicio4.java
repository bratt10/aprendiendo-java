
import java.util.Scanner;


public class ejercicio4 {
    public static void main(String[] args) {
    Scanner entrada = new Scanner(System.in);   
    int [] nombre = new int [20];
    for(int i=0;i<nombre.length;i++){
        System.out.print((i+1)+" Ingrese un numero: ");
        nombre[i]=entrada.nextInt();
    }
    for(int i=0;i<10;i++){
        System.out.println(nombre[i]);
        System.out.println(nombre[19-i]);
    }
    entrada.close();
    }
 }


