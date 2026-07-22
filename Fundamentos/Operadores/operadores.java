import java.util.Scanner;
public class operadores {
    public static void main(String[] args) {
    
    Scanner entrada = new Scanner(System.in);
    
    final float dineroP;
    
    Float dineroL, dineroj;
    
    System.out.print("Ingrese dinero de guillermo: ");
    
    dineroP=entrada.nextFloat();
    
    dineroL = dineroP/2;
    
    System.out.printf("El dinero de Luis es: %.3f%n ", dineroL);
    
    dineroj=(dineroP+dineroL)/2;
    
    System.out.printf("El dinero de juan es: %.3f%n", dineroj);
    
    float total=dineroP+dineroL+dineroj;
    
    System.out.printf("La cantidad de dinero que contienen los 3 es de: %.3f%n", total);
    
    entrada.close();
}

}