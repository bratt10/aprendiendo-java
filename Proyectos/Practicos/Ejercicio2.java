
import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        String nombre;
        int tipo_empleado;
        final double sueldo;
        System.out.print("Ingrese nombre: ");
        nombre=entrada.nextLine();
        System.out.print("Tipo de empleado: ");
        tipo_empleado=entrada.nextInt();
        entrada.nextLine();
        System.out.print("Ingrese sueldo: ");
        sueldo=entrada.nextDouble();
        switch (tipo_empleado) {
            case 1:
                Double Aumento=sueldo*0.05;
                Double Total = sueldo+Aumento;
                System.out.println("Su aumento de sueldo del 5% su sueldo queda en: "+Total);
                break;
            case 2:
                Double Aumento2=sueldo*0.07;
                Double Total2= sueldo+Aumento2;
                System.out.println("Su aumento de sueldo del 7% su sueldo queda en: "+Total2);
            break;
            case 3:
                Double Aumento3=sueldo*0.09;
                Double Total3= sueldo+Aumento3;
                System.out.println("Su aumento de sueldo del 9% su sueldo queda en: "+Total3);
            break;
            case 4:
                Double Aumento4=sueldo*0.12;
                Double Total4= sueldo+Aumento4;
                System.out.println("Su aumento de sueldo del 12% su sueldo queda en: "+Total4);
            break;
            case 5:
                Double Aumento5=sueldo*0.15;
                Double Total5= sueldo+Aumento5;
                System.out.println("Su aumento de sueldo del 15% su sueldo queda en: "+Total5);
            break;
        
            default:
            System.out.println("Estado incorrecto (1-5)");
                break;
        }
        
    entrada.close();
    }
    
}
