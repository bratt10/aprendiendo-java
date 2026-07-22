package POO;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
    Scanner entrada =new Scanner(System.in);
    int n1,n2;
    System.out.print("Ingrese un numero: ");
    n1=entrada.nextInt();
    System.out.print("Ingrese un numero: ");
    n2=entrada.nextInt();
    metodosoperacion op = new metodosoperacion();
    op.sumar(n1, n2);
    op.resta(n1, n2);
    op.multiplicacion(n1, n2);
    op.division(n1, n2);
    op.mostraresultados();
    entrada.close();
    }


}
