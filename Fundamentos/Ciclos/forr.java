
import java.util.Scanner;

public class forr {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int contador;
        System.out.print("Ingrese la cantidad donde tiene que contar: ");
        contador=entrada.nextInt();
        for(int i=2; i<=contador; i+=2){
            System.out.println(i);
        }
    entrada.close();
    }
    
}
