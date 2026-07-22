import java.util.Scanner;
public class operadores2{
    public static void main(String[]args){
    Scanner entrada = new Scanner(System.in);
    float participacion, primerexamen, segundoexamen, examenfinal;
    System.out.print("Ingrese la nota de participacion: ");
    participacion=entrada.nextFloat();
    System.out.print("Ingrese nota de primer examen: ");
    primerexamen=entrada.nextFloat();
    System.out.print("Ingrese nota de segundo examen: ");
    segundoexamen=entrada.nextFloat();
    System.out.print("Ingrese nota de examen final: ");
    examenfinal=entrada.nextFloat();
    participacion *= 0.10;
    primerexamen *= 0.25;
    segundoexamen *= 0.25;
    examenfinal *= 0.40;
    float total= participacion+primerexamen+segundoexamen+examenfinal;
    System.out.printf("la calificacion final es de: %.1f%n",total);

    entrada.close();
    }
}
