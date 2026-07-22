package POO;

import java.util.Scanner;

/*pedir 2 numeros sumarlos y multiplicarlos, y despues pedir
 otro numero y ese numero dividirlo con 
 la suma de la multiplicacion y la suma*/
public class practica {
    Scanner entrada = new Scanner(System.in);
//atributos
    int numero1,numero2,pedirnumeros;
    int sumar;
    int multiplicacion;
    int numero3;
    int sumatotal;
    int division;
    public void pedirnumeros(){
        System.out.print("Ingrese 1 un numero: ");
        numero1=entrada.nextInt();
        entrada.nextLine();
        System.out.print("Ingrese 2 un numero: ");
        numero2=entrada.nextInt();
    } 
    public void sumar(){
        sumar=numero1+numero2;
    } 
    public void multiplicacion2(){
        multiplicacion=numero1*numero2;
    } 
    public void pedirnumero3(){
        System.out.print("Ingrese el numero 3: ");
        numero3=entrada.nextInt();
    }
    public void sumatotal(){
        sumatotal=sumar+multiplicacion;
    } 
    public void division(){
        division=sumatotal/numero3;
    }
    public void mostraresultado(){
        System.out.println("La suma es de: "+sumar);
        System.out.println("La multiplicacion es de: "+multiplicacion);
        System.out.println("La suma total de la multiplicacion y suma: "+sumatotal);
        System.out.println("La division de la suma total con el numero 3 ingresado es: "+division);
    entrada.close();
    }
}
