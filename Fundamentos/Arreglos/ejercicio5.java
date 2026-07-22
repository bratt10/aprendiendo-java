
import java.util.Scanner;

public class ejercicio5 {
    public static void main(String[] args) {
    Scanner entrada=new Scanner(System.in);
    int a[],b[],c[];
    a=new int[10];
    b=new int[10];
    c=new int[20];

    //pedir a
    System.out.println("DIGITE EL ARREGLO A");
    for(int i=0;i<10;i++){
        System.out.print((i+1)+" Digite un numero: ");
        a[i]=entrada.nextInt();
    } 
    System.out.println("DIGITE EL ARREGLO B");
    for(int i=0;i<10;i++){
        System.out.print((i+1)+" Digite un numero: ");
        b[i]=entrada.nextInt();
    }
    int j=0;
    for(int i=0;i<10;i++){
        c[j] = a[i];
        j++;
        c[j] = b[i];
        j++;
    }
    System.out.println(" Tercer arreglo es: ");
    for(int i=0;i<20;i++){
        System.out.print(c[i]+" ");

    }

    entrada.close();
    }
    
}
