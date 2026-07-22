
import java.util.Scanner;
public class ejercicio9 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int [] numero = new int[10];
        int [] auxiliar = new int[10];
        int n;
        for(int i=0;i<10;i++){
            System.out.print((i+1)+". Ingrese numero: ");
            numero[i]=entrada.nextInt();
        }
        System.out.println("La cantidad que desea desplazar: ");
        n=entrada.nextInt();
        for(int i=0;i<10;i++){
            if (i-n>=0) 
            {
            auxiliar[i-n]=numero[i];
        }    
        }
        for(int i=0;i<10;i++){
            System.out.print(auxiliar[i]+" ");
        }
        entrada.close();
    }    
}
