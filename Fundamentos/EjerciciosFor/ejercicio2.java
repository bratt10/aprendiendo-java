import java.util.Scanner;

public class ejercicio2 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int pruebas, casos = 0, minutos, suma = 0;
        System.out.print("Ingrese la cantidad de pruebas que va a ejecutar: ");
        pruebas = entrada.nextInt();
        for (int i = 1; i <= pruebas; i++) {
            System.out.print(i + " Ingrese los minutos: ");
            minutos = entrada.nextInt();
            if (minutos < 5 || minutos > 30) {
                System.out.println("ERROR: MINUTOS FUERA DE RANGO");
                break;
            }
            suma += minutos;
            casos++;
            if (suma > 480) {
                System.out.println("Superó la cantidad de 8 horas.");
                System.out.println("Total de casos completados: " + (casos - 1)); 
                System.out.println("Total de minutos acumulados: " + (suma - minutos)); 
                break;
            }
        }
        if (suma <= 480) {
            System.out.println("Se completaron todas las pruebas.");
            System.out.println("Total de casos completados: " + casos);
            System.out.println("Total de minutos acumulados: " + suma);
        }
    entrada.close();
    }
}

