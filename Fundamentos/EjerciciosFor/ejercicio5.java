import java.util.Scanner;
public class ejercicio5 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int archivos,si=0,no=0;
        String evaluar;
        System.out.print("Ingrese la cantidad de archivos que va a evaluar: ");
        archivos=entrada.nextInt();
        entrada.nextLine();
        for(int i=1;i<=archivos;i++){
            System.out.print("El archivo " +(i)+" Tiene error: ");
            evaluar = entrada.nextLine().toLowerCase().trim();
            if (evaluar.equals("si")) {
                si++;
            }
            else if (evaluar.equals("no")) {
                no++;
            }
            else{
                System.out.println("Entrada no valida, Responde con 'si' o 'no'");
            i--;
            }
        }
        System.out.println("La cantidad de archivos que no tuvo ningun error fue de: "+no);

    entrada.close();
    }
}
