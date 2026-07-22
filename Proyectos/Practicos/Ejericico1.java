
import java.util.Scanner;

public class Ejericico1 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        String palabra;
        char palabrachar;
        System.out.print("Ingrese una letra: ");
        palabra=entrada.next().toLowerCase();
        
        if (palabra.length()>0) {
            palabrachar = palabra.charAt(0);
            if (palabrachar=='a'||palabrachar=='e'||palabrachar=='i'||palabrachar=='o'||palabrachar=='u') {
                System.out.println("La letra ingresada es una vocal");
            }
            else{
                System.out.println("Es una consonante");
            }
        }
        
    entrada.close();
    }
    
}
