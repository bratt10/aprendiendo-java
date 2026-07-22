
import java.util.Scanner;

public class busquedaejercicio {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int numero []=new int[10];
        int dato;
        boolean verificacion=false;
        
        System.out.println("Llenar el arreglo");
        for(int i=0;i<10;i++){
            System.out.print("Ingrese un numero: ");
            numero[i]=entrada.nextInt();
        }
        System.out.print("Ingrese el dato que va buscar: ");
        dato=entrada.nextInt();
        int i=0;
        while (i<10 && verificacion==false) {
            if (numero[i]==dato) {
                verificacion=true;
            }
            i++;
        }
        if (verificacion==false) {
            System.out.println("El numero no fue encontrado");
        }
        else{
            System.out.println("El numero fue encontrado en la posicion "+(i-1));
        }

    entrada.close();
    }
}
