
import java.util.Scanner;
public class ejercicio7 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int [] numero = new int [10];
        int numerorelleno;
        int posicion;
        for(int i=0;i<8;i++){
            System.out.print("Ingrese el numero para llenar el arreglo: ");
            numero[i]=entrada.nextInt();
        }
        entrada.nextLine();
        System.out.print("Ingrese el numero que quiere agregar al arreglo: ");
        numerorelleno=entrada.nextInt();
        System.out.print("Ingrese la posicion del dato: ");
        posicion=entrada.nextInt();
        if (posicion>8 || posicion<0) {
            System.out.println("Posicion invalidada.debe estar entre 0-8");               
        }
        else{
            for(int i=8;i>posicion;i--){
                numero[i]=numero[i-1];   
            }
        numero[posicion]=numerorelleno;
        }
        for(int a:numero){
            System.out.print(a+" ");
            
        }

    entrada.close();
    }
}
