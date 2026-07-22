import java.util.Scanner;

public class ejerciciosegundaevaluacion {
   public static void main(String[] args) {
      Scanner entrada = new Scanner(System.in);
      String nombres [],opcion,aux;
      int cantidad;
      System.out.print("Ingrese la cantidad de nombres: ");
      cantidad=entrada.nextInt();
      entrada.nextLine();
      nombres = new String[cantidad];
      for(int i=0;i<cantidad;i++){
         System.out.print((i+1)+". Ingrese el nombre: ");
         nombres[i]=entrada.nextLine();  
      }
      System.out.print("Quiere que aparezca los nombres de forma ascendente (A) o desencente (D): ");
      opcion=entrada.next().toUpperCase();
      if (opcion.equals("A")) {
         for(int i=0;i<cantidad-1;i++){
            for(int j=0;j<cantidad-1;j++){
               if (nombres[j].compareTo(nombres[j+1])>0) {
                  aux=nombres[j];
                  nombres[j]=nombres[j+1];
                  nombres[j+1]=aux;
               }
            }
         }
         for(String i:nombres){
            System.out.print(i+",");
         }
      }
      else if (opcion.equals("D")) {
         for(int i=0;i<cantidad-1;i++){
            for(int j=0;j<cantidad-1;j++){
               if (nombres[j].compareTo(nombres[j+1])<0) {
                  aux=nombres[j];
                  nombres[j]=nombres[j+1];
                  nombres[j+1]=aux;
               }
            }
         }
         for(String i:nombres){
            System.out.print(i+",");
         }
      }
      else{
         System.out.println("ERROR: OPCION ELEGIDA INCORRECTA");
      }
   entrada.close();
   }
    
}
