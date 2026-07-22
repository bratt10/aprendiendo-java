package POO;

import java.util.Scanner;

public class Mainejercicio {
    public static void main(String[] args) {
        Scanner entrada=new Scanner(System.in);
        int n1,n2,n3;
        System.out.print("Ingrese el primer numero: ");
        n1=entrada.nextInt();
        System.out.print("Ingrese el segundo numero: ");
        n2=entrada.nextInt();
        System.out.print("Ingrese el tercer numero: ");
        n3=entrada.nextInt();

        ejercicio op = new ejercicio();
        op.promedio(n1, n2, n3);
        op.numero_mayor(n1, n2, n3);
        op.numero_menor(n1, n2, n3);
        op.orden(n1,n2,n3);
        op.mostraresultados();
    entrada.close();
    }
    
}
