
import java.util.Scanner;

public class ejercicio11 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int cantidad;
        String nombre;
        System.out.print("Ingrese la cantidad de usuarios que desean registrarse: ");
        cantidad=entrada.nextInt();
        entrada.nextLine();
        for(int i=1;i<=cantidad;i++){
            System.out.print("Ingrese su nombre: ");
            nombre=entrada.nextLine();
            System.out.println("Su nombre "+nombre+" registrado con exito");
        }
 
     entrada.close();
    } 
}
