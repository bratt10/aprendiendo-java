
import java.util.Scanner;

public class ejercicio3 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int conteo_positivos=0,conteo_negativos=0,ceros=0,contador=0;
        float mediapositivos, medianegativos, sumapositivos=0,sumanegativos=0;
        int [] numero=new int[5];
        for(int i=0;i<5;i++){
            System.out.print((i+1)+ " Ingrese numero: ");
            numero[i]=entrada.nextInt();
            contador++;
        if (numero[i]>0) {
            sumapositivos+=numero[i];
            conteo_positivos++;
        }
        else if (numero[i]<0) {
            sumanegativos+=numero[i];
            conteo_negativos++;
        }
        else{
            ceros++;
        }
        }
        if (conteo_positivos==0) {
            System.out.println("No se puede sacar la media de numeros positivos");
        }
        else{ mediapositivos=sumapositivos/conteo_positivos;
            System.out.println("La media de numeros positivos: "+mediapositivos);
        }
        if (conteo_negativos==0) {
            System.out.println("No se puede sacar la media de numeros negativos");            
        }
        else{
            medianegativos=sumanegativos/conteo_negativos;
            System.out.println("La media de numeros negativos: "+medianegativos);
        }
    System.out.println("Cantidad de 0 ingresados es: "+ceros);


        entrada.close();
    }    
}
