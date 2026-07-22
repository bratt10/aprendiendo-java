
import java.util.Scanner;

public class ejercicio10 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int segundos=0, tareas, contador=0;
        do{
            System.out.print("Ingrese los segundos de la tarea : ");
            tareas=entrada.nextInt();
            if (tareas<0) {
            System.out.println("El tiempo no puede ser negativo");
            continue;
            }
            if (segundos+tareas>300) {
                break;
            }
            segundos+=tareas;
            contador++;
        }
        while (segundos<300);
        System.out.println("La cantidad de tareas que se ejecutaron fueron: "+contador);
        entrada.close();
    }    
}
