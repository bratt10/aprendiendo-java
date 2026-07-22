
public class ejercicio14 {
    public static void main(String[] args) {
        int filas = 5; 

        for (int i = 1; i <= filas; i++) {
    
            for (int j = 0; j < filas - i; j++) {
                System.out.print(" ");
            }

            for (int j = 0; j < (2 * i - 1); j++) {
                System.out.print("*");
            }

            System.out.println(); 
        }
    }
}
