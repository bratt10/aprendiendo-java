
import java.util.ArrayList;
import java.util.Scanner;

public class ejercicio11 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int[] numero = new int[10];
    ArrayList<Integer> pares = new ArrayList<>();
    ArrayList<Integer> impares = new ArrayList<>();
    for(int i=0;i< numero.length;i++){
        System.out.print((i+1)+". Ingrese un numero: ");
        numero[i]=entrada.nextInt();
        if (numero[i]>0) {
            if (numero[i]%2==0) {
                pares.add(numero[i]);
            }
            else{
                impares.add(numero[i]);
            }
        }
        else{
            System.out.println("ERROR NUMERO INGRESADO ES MENOR QUE NEGATIVO");
            i--;
            continue;
        }
    }
    System.out.println("Los numeros pares son "+pares);
    System.out.println("Los numeros impares son "+impares);

       entrada.close();
    }   
}
