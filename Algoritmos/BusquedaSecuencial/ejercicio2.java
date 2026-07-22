
import java.util.Scanner;

public class ejercicio2 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int numero[]={2,50,4,7,6,9,10,3,5,2,};
        int dato;
        boolean verificar=false;
        System.out.print("Ingrese el dato que desea buscar: ");
        dato=entrada.nextInt();
        int i=0;
        while (i<numero.length && verificar==false ) {
            if (numero[i]==dato) {
                verificar=true;
            }
            i++;
        }
        if (verificar==false) {
            System.out.println("NUMERO NO ENCONTRADO");          
        }
        else{
            System.out.println("Numero encontrado en la posicion "+(i-1));
        }
        entrada.close();
    }    
}
