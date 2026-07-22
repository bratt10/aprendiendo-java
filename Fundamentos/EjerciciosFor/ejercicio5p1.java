import java.util.Scanner;
public class ejercicio5p1 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int aprendices;
        char consulta;
        int ausentes=0, presentes=0;
        System.out.print("Ingrese la cantidad de aprendices: ");
        aprendices=entrada.nextInt();
        for(int i=1; i<=aprendices;i++){
            System.out.print("El aprendiz "+(i)+" vino a formacion: ");
            consulta=entrada.next().toUpperCase().trim().charAt(0);
            if (consulta=='P') {
                presentes++;
            }
            else if (consulta=='A') {
                ausentes++;
            }
            else{
                System.out.println("EROR: INGRESE 'P' O 'A'");
                i--;
            }
        }
    System.out.println("La cantidad de aprendices presentes: "+presentes);
    System.out.println("La cantidad de aprendices ausentes: "+ausentes);
    entrada.close();
    }
    
}
