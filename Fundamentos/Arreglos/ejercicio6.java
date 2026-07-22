import java.util.Scanner;
public class ejercicio6 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int [] numero=new int[10];
        boolean creciente=false, decreciente=false;
        System.out.println("Llenar el arreglo");
        for(int i=0;i<10;i++){
            System.out.print((i+1)+". Diligie un numero:");
            numero[i]=entrada.nextInt();
        }
        for(int i=0;i<9;i++){
            if (numero[i]<numero[i+1]) {
                creciente=true;
            }
            if (numero[i]>numero[i+1]){
                decreciente=true;
            }
        }
        if (creciente==true && decreciente==false) {
            System.out.println("El arreglo esta en forma creciente");
        }
        else if(creciente==false && decreciente==true){
            System.out.println("El arreglo esta en forma decreciente");
        
        }
        else if(creciente==true && decreciente==true){
            System.out.println("El arreglo esta desordenado");
        }
        else if (creciente == false && decreciente == false) {
            System.out.println("Todos los numeros son iguales");
            
        }
      entrada.close();
    }  

}
