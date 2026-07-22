import java.util.Scanner;
public class ejercicio9 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int tiempo, totalCaida = 0, servidores = 0;
        
        while (totalCaida <= 120) {
            System.out.print("Ingrese el tiempo de inactividad del servidor en minutos: ");
            tiempo = entrada.nextInt();
            
            if (tiempo > 0) {
                totalCaida += tiempo;
                servidores++;
            }
            
            if (totalCaida > 120) {
                break;
            }
        }
        System.out.println("Cantidad de servidores con fallas: " + servidores);
    entrada.close();
    }
}

