
import java.util.Scanner;

public class FINALTOTALBURBUJA {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        String nombres [],auxnombre,opcion;
        int edades [], cantidadepersonas, auxedad;
        //int [] numero=new int[10];
        System.out.print("Cantidad de personas: ");
        cantidadepersonas=entrada.nextInt();
        entrada.nextLine();
        nombres=new String[cantidadepersonas];
        edades=new int[cantidadepersonas];
        for(int i=0;i<cantidadepersonas;i++){
            System.out.print((i+1)+". Nombre: ");
            nombres[i]=entrada.nextLine();

            System.out.print(" Edad:");
            edades[i]=entrada.nextInt();
            entrada.nextLine();
        }
        System.out.println("DESEAS ORDENAR POR NOMBRE (A) O POR EDAD (E)?: ");
        opcion=entrada.nextLine().toUpperCase();
        if (opcion.equals("A")) {
            for(int i=0;i<cantidadepersonas-1;i++){
                for(int j=0;j<cantidadepersonas-1;j++){
                    if (nombres[j].compareTo(nombres[j+1])>0) {
                        auxnombre=nombres[j];
                        nombres[j]=nombres[j+1];
                        nombres[j+1]=auxnombre;
                        
                        auxedad=edades[j];
                        edades[j]=edades[j+1];
                        edades[j+1]=auxedad;
                    }
                }
            }
            for(int i=0;i<cantidadepersonas;i++){
                System.out.println(nombres[i]+" - "+edades[i]);
            }
            
        }
        if (opcion.equals("E")) {
            for(int i=0;i<cantidadepersonas-1;i++){
                for(int j=0;j<cantidadepersonas-1;j++){
                    if (edades[j]>edades[j+1]) {
                        auxedad=edades[j];
                        edades[j]=edades[j+1];
                        edades[j+1]=auxedad;
                        
                        auxnombre=nombres[j];
                        nombres[j]=nombres[j+1];
                        nombres[j+1]=auxnombre;
                    }
                }
            }
            for(int i=0;i<cantidadepersonas;i++){
                System.out.println(nombres[i]+" - "+edades[i]);
            }
        }        
        
    entrada.close();
    }
    
}
