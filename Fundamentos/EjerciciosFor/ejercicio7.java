import java.util.Scanner;
public class ejercicio7 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int horas, lineas, suma=0,maxLineas=0,maxHoras=0;
        System.out.print("Ingrese la cantidad de horas que va a desarrollar: ");
        horas=entrada.nextInt();
        for(int i=1;i<=horas;i++){
            System.out.print((i)+" Ingrese las lineas que uso: ");
            lineas=entrada.nextInt();
            suma +=lineas;
            if (lineas>maxLineas) {
                maxLineas=lineas;
                maxHoras=i;
            }
        }   
        System.out.println("La hora mas producida fue "+maxHoras+" con "+maxLineas);
        System.out.println("El total de lineas escritas fue de "+suma);
     entrada.close();
     }
    
}
