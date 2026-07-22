import java.util.Scanner;
public class ejercicio15perfecto {
    public static void main(String[] args) {
        Scanner entrada=new Scanner(System.in);
        int edades, contador=0, edad_media=0, mayores18=0,sumaedades=0,masde175=0;
        double altura, altura_media=0,sumaaltura=0;
        for(int i=1; i<=5;i++){
            contador++;
            System.out.print("Ingrese la "+contador+" edad: ");
            edades=entrada.nextInt();
            System.out.print("Ingrese la "+contador+" altura: ");
            altura=entrada.nextDouble();
            sumaedades+=edades;
            sumaaltura+=altura;
            if (edades>=18) {
                mayores18++;
            }
            if (altura>1.75) {
                masde175++;
            }
        }
        edad_media=sumaedades/contador;
        altura_media=sumaaltura/contador;
        System.out.println("La edad media es de: "+edad_media);
        System.out.println("La altura media es de: "+altura_media);
        System.out.println("Los cantidad de 18 son: "+mayores18);
        System.out.println("Los cantidad que miden mas de 1,75 son: "+masde175);
    entrada.close();
    }
    
}
