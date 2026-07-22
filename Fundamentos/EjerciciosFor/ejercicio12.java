import java.util.Scanner;

public class ejercicio12 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int numFacturas, contador = 0;
        double valorFactura, total = 0;

        System.out.print("Ingrese la cantidad de facturas a procesar: ");
        numFacturas = entrada.nextInt();

        for (int i = 1; i <= numFacturas; i++) {
            System.out.print("Ingrese el valor de la factura " + i + ": ");
            valorFactura = entrada.nextDouble();

            total += valorFactura;
            contador++;

            if (total > 1000000) {
                System.out.println("Se ha alcanzado el límite de $1'000.000.");
                break;
            }
        }

        System.out.println("Total acumulado: $" + total);
        System.out.println("Facturas procesadas antes del límite: " + contador);
    entrada.close();
    }
}
