
import java.util.Scanner;

/*Ejercicio 11: Leer 5 elementos numéricos que se introducirán 
ordenados de forma creciente. Éstos los guardaremos en una tabla 
de tamaño 10. Leer un número N, e insertarlo en el lugar
 adecuado para que la tabla continúe ordenada.*/
public class ejercicio10 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int [] numero = new int[10];
        boolean creciente = true;
        int numeros, sitio_numero=0, j=0;
        System.out.println("Llenar el arreglo");
        do{
         for(int i=0;i<5;i++){
            System.out.println((i+1)+". Ingrese un numero");
            numero[i]=entrada.nextInt();
         }   
         for (int i=0;i<4;i++){
            if (numero[i]< numero[i+1]) {
                creciente=true;
            }
            if (numero[i]>numero[i+1]) {
                creciente=false;
            
            break;
        }
        if (creciente== false) {
            System.out.println("Arreglo no esta de forma creciente vuelva a digitar\n");
        }
         }
        }while(creciente==false);
        System.out.print("Digite un elemento a insertar: ");
        numeros=entrada.nextInt();

        while (numero[j]<numeros && j<5) {
            sitio_numero++;
            j++;
        }
        for(int i=4;i>=sitio_numero;i--){
            numero[i+1] = numero[i];
        }
        numero[sitio_numero]=numeros;
        
        System.out.println("El arreglo queda: ");
        for(int i=0;i<6;i++){
            System.out.println(numero[i]);
        }
    entrada.close();
    }
}
