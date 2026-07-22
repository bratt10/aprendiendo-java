package POO.EJERCICIOS;

import java.util.Scanner;

public class MainEjericio3 {
    public static int indiceCocheBarato(EJERCICIO3 coches[]){
        float precio;
        int indice=0;
        
        precio=coches[0].getprecio();
        for(int i=1;i<coches.length;i++){
            if (coches[i].getprecio()<precio ) {
                precio=coches[i].getprecio();
                indice=i;
            }
        }
        return indice;
    }
    public static void main(String[] args) {
        Scanner entrada=new Scanner(System.in);
        String marca,modelo;
        float precio;
        int numeroVehiculos,indiceBarato;

        System.out.print("Ingrese la cantidad de vehiculos: ");
        numeroVehiculos=entrada.nextInt();
        //creamos los objetos para los coches
        EJERCICIO3 coches []=new EJERCICIO3[numeroVehiculos];

        for(int i=0;i<coches.length;i++){
            entrada.nextLine();
            System.out.println("Digite las caracteristicas del coche: "+(i+1));
            System.out.print("Introduzca marca: ");
            marca=entrada.nextLine();
            System.out.print("Introduzca modelo: ");
            modelo=entrada.nextLine();
            System.out.print("Introduzca precio: ");
            precio=entrada.nextFloat();

            coches[i]= new EJERCICIO3(marca, modelo, precio);
        }
        indiceBarato=indiceCocheBarato(coches);
        System.out.println("\nEl coche mas barato es: ");
        System.out.println(coches[indiceBarato].mostrardatos());
    entrada.close();
    }
    
}
