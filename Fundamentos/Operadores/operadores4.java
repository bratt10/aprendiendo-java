import java.util.Scanner;
public class operadores4 {
    public static void main(String[] args) {
        Scanner entrada =new Scanner(System.in);
        int horas, semanas, dias, horas2;
        System.out.print("Digite numero de horas: ");
        horas=entrada.nextInt();
        semanas=horas/168;
        dias= horas%168/24;
        horas2=horas%24;
        System.out.println("el equivalente es: ");
        System.out.println("semanas: "+ semanas);
        System.out.println("Dias: "+ dias);
        System.out.println("horas: "+horas2);
    entrada.close();
    }
    
}
