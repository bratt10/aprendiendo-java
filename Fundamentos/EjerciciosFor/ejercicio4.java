//1000 mg=1gb
import java.util.Scanner;
public class ejercicio4 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int empleados, suma=0,mg,contador=0;
        System.out.print("Ingrese la cantidad de empleados: ");
        empleados=entrada.nextInt();
        for(int i=1;i<=empleados;i++){
            System.out.print((i)+" Empleado ingrese la cantidad de MB que a consumido: ");
            mg=entrada.nextInt();
            contador++;
            suma+=mg;
            if (suma>=1000) {
            break;
            } 
            System.out.println("Limite diario no alcanzado, acomulado "+suma+" MB");
        }
        if (suma<1000) {
            System.out.println("El limite de 1GB no se alcanzo, un acomulado de "+suma+" MB");
        }
        else{
            System.out.println("La cantidad de empleados que usaron internet antes de alcanzar el límite fue: " + contador);
        }
    entrada.close();
    }
    
}
