
import java.util.Scanner;

public class evaluacion {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int  numeros [],elementos,aux;
        String letra;
        System.out.print("Cuantos numeros va ingresar al arreglo: ");
        elementos=entrada.nextInt();
        numeros=new int [elementos];
        for(int i=0;i<elementos;i++){
            System.out.print((i+1)+". Ingrese un numero: ");
            numeros[i]=entrada.nextInt();
        }
        System.out.print("Como quieres el orden de forma (A)ascendente o (D)descendente: ");
        letra=entrada.next().toUpperCase();
        if (letra.equals("A")) {
            for(int i=0;i<elementos-1;i++){
                for(int j=0;j<elementos-1;j++){
                    if (numeros[j]>numeros[j+1]) {
                        aux=numeros[j];
                        numeros[j]=numeros[j+1];
                        numeros[j+1]=aux;
                    }
                }
               }
               System.out.println("En forma Ascendente es: ");
               for(int i=0;i<elementos;i++){
                System.out.print(numeros[i]+" ");
            }
        }
        else if (letra.equals("D")) {
            for(int i=0;i<elementos-1;i++){
                for(int j=0;j<elementos-1;j++){
                    if (numeros[j]>numeros[j+1]) {
                        aux=numeros[j];
                        numeros[j]=numeros[j+1];
                        numeros[j+1]=aux;
                    }
                }
               }
            System.out.println("Los numeros en orden Desencente es: ");
            for(int i=elementos-1;i>=0;i--){
                System.out.print(numeros[i]+" ");
            }
        }
        else{
        System.out.println("ERROR: opcion diligenciada incorrecta");
        }

        

        entrada.close();
    }    
}
