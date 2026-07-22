
import java.util.Scanner;

public class EJERCICIOFINALARREGLOS {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        float [] nota1 = new float[5];
        float [] nota2 = new float[5];
        float [] nota3 = new float[5];
        float sumanota1=0,sumanota2=0,sumanota3=0;
        int N;
        boolean valido1=true,valido2=true,valido3=true;
       
        do{
        valido1=true;
        System.out.println("Ingrese las notas del primer semestre");
        for(int i=0;i<5;i++){
        System.out.print((i+1)+". Ingrese la nota: ");
        nota1[i]=entrada.nextFloat();
            if (nota1[i]<=0 || nota1[i] >5) {
                valido1=false;
            }
        }
        } while(valido1==false);
       
        do{
        valido2=true;
        System.out.println("Ingrese las notas del segundo semestre");
        for(int i=0;i<5;i++){
            System.out.print((i+1)+". Ingrese la nota: ");
            nota2[i]=entrada.nextFloat();
            if (nota2[i]<=0 || nota2[i] >5) {
                valido2=false;
            }
        }
        }while(valido2==false);
        
        do{
        valido3=true;
        System.out.println("Ingrese las notas del tercer semestre");
        for(int i=0;i<5;i++){
            System.out.print((i+1)+". Ingrese la nota: ");
            nota3[i]=entrada.nextFloat();
            if (nota3[i]<=0 || nota3[i] >5) {
                valido3=false;
            }
        }
        }while(valido3==false);
        
        System.out.println("**Nota media de los alumnos el primer semestre**");
        for(int i=0;i<5;i++){
            sumanota1+=nota1[i]/5;
        }
        System.out.printf("El promedio de las notas del primer semestre es de: %.1f%n", sumanota1);

        System.out.println("**Nota media de los alumnos el segundo semestre**");
        for(int i=0;i<5;i++){
            sumanota2+=nota2[i]/5;
        }
        System.out.printf("El promedio de las notas del segundo semestre es de: %.1f%n", sumanota2);

        System.out.println("**Nota media de los alumnos el tercer semestre**");
        for(int i=0;i<5;i++){
            sumanota3+=nota3[i]/5;
        }
        System.out.printf("El promedio de las notas del tercer semestre es de: %.1f%n", sumanota3);

        System.out.print("Ingrese la posicion del alumno que desea conocer la media de sus notas: ");
        N=entrada.nextInt();
        if (N>5 || N<0) {
            System.out.println("ERROR: POSICIÓN FUERA DE RANGO");
        }
        else{
            float mediaposicion = (nota1[N]+nota2[N]+nota3[N])/3;
            System.out.printf("La nota media de la posicion %d es: %.1f%n",N,mediaposicion);
        }
        
    entrada.close();
    }

           
}                    

