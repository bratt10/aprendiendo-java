import java.util.Scanner;

import java.util.ArrayList;
public class araay {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        ArrayList <Integer> numero = new ArrayList<>();
        System.out.print("Ingrese un numero: ");
        int numeros=entrada.nextInt();
        numero.add(numeros);
        for(Integer n: numero){
            System.out.println(n);
        }
    entrada.close();
    }
    
}
