
import java.util.Scanner;

public class ContarVocales {
    public static void main(String[] args) {
    Scanner entrada = new Scanner(System.in);
    String vocales;
    int contador=0;
    System.out.println("Ingrese la palabra: ");
    vocales=entrada.nextLine();
    for(int i=0;i<vocales.length();i++){
        char caracter=vocales.charAt(i);
        if (caracter=='a'||caracter=='e'||caracter=='i'||caracter=='o'||caracter=='u') {
            contador++;
        }
    }
    System.out.println("La cantidad de vocales de la palabra "+vocales+" es "+contador);
    entrada.close();
    }
}
