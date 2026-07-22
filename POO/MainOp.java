package POO;
import java.util.Scanner;

public class MainOp {
    public static void main(String[] args) {
        Scanner entrada =new Scanner(System.in);
        int n1,n2;
        System.out.print("Ingrese un numero: ");
        n1=entrada.nextInt();
        System.out.print("Ingrese un numero: ");
        n2=entrada.nextInt();
        Operacion op = new Operacion();
        System.out.println("La suma es: "+op.sumar(n1, n2));
        System.out.println("La resta es: "+op.restar(n1, n2));
        System.out.println("La multiplicacion es: "+op.multiplicar(n1, n2));
        System.out.println("La division es: "+op.dividir(n1, n2));       
    entrada.close();
    }
    
}
