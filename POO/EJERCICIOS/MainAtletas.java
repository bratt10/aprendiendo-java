package POO.EJERCICIOS;

import java.util.Scanner;

public class MainAtletas {
public static int cantidadAtletas;
    public static void main(String[] args) {
        int numerodejugador;
        String nombre ;
        float carrera;
        Scanner entrada = new Scanner(System.in);
        
        System.out.print("Ingrese la cantidad de atletas: ");
        cantidadAtletas=entrada.nextInt();

        Atletas corredores []= new Atletas[cantidadAtletas];
        for(int i=0;i<corredores.length;i++){
            System.out.println("CARACTERISTICAS DEL CORREDOR "+(i+1));
            System.out.print("El numero del atleta: ");
            numerodejugador=entrada.nextInt();
            entrada.nextLine();
            System.out.print("El nombre del atleta: ");
            nombre=entrada.nextLine();
            System.out.print("La velocidad del corredor: ");
            carrera=entrada.nextFloat();

            corredores[i]=new Atletas(numerodejugador, nombre, carrera);
        }
        float menorcarrera;
        int indice=0;
        menorcarrera=(corredores[0].getcarrera());
        for(int i=1;i<corredores.length;i++){
            if (corredores[i].getcarrera()<menorcarrera) {
                menorcarrera=corredores[i].getcarrera();
                indice=i;
                
            }
        }
        System.out.println("El atleta ganador es: ");
        System.out.println(corredores[indice].mostrardatos());

    entrada.close();
    }
    
}
