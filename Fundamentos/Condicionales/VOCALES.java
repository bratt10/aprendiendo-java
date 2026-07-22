
import java.util.Scanner;

public class VOCALES {
    public static void main(String[] args) {
        Scanner entrada= new Scanner(System.in);
        String palabra;
        int contador=0;
        System.out.println("Ingrese una palabra");
        palabra=entrada.nextLine();
        palabra=palabra.toLowerCase();
        for(int i=0;i<palabra.length();i++){
            char caracter= palabra.charAt(i);
            if (caracter=='a'||caracter=='e'||caracter=='i'||caracter=='o'||caracter=='u') {
                contador++;
            }
        }
        System.out.println("La palabra tiene "+contador+" Vocales");
    entrada.close();
    }
    
}
