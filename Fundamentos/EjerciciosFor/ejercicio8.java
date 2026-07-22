import java.util.Scanner;
public class ejercicio8 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int aprendices, aprobados = 0, reprobados = 0, nota;
        System.out.print("Ingrese la cantidad de aprendices: ");
        aprendices = entrada.nextInt();
        for (int i = 1; i <= aprendices; i++) {
            System.out.print("Ingrese la nota del aprendiz " + i + " (0-100): ");
            nota = entrada.nextInt();
            
            if (nota >= 0 && nota <= 100) {
                if (nota >= 60) {
                    aprobados++;
                } else {
                    reprobados++;
                }
            } else {
                System.out.println("Nota inválida. Debe estar entre 0 y 100.");
                i--; // Para repetir la entrada de la nota incorrecta
            }
        }
        System.out.println("Aprobados: " + aprobados);
        System.out.println("Reprobados: " + reprobados);
        entrada.close();
    }
}
