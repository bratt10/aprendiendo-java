import java.util.Scanner;
public class suma{
    public static void main(String[]args){
    Scanner entrada = new Scanner(System.in);
    float nota1,nota2,nota3;
    System.out.print("Ingrese 3 numeros: ");
    nota1=entrada.nextFloat();
    nota2=entrada.nextFloat();
    nota3=entrada.nextFloat();
    float suma=nota1+nota2+nota3;
    System.out.print("La suma es de: "+suma);
    entrada.close();
    }
}
