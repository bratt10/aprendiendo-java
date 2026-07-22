
import javax.swing.JOptionPane;

public class ejercicio14 {
    public static void main(String[] args) {
        int sueldo,contador_suma=0,contador_mayores=0,contador=1;
        for (int i=1;i<=10;i++){
            sueldo=Integer.parseInt(JOptionPane.showInputDialog("Ingrese "+ contador+" sueldo: "));
            contador++;
            contador_suma+=sueldo;
            if (sueldo>=1000) {
                contador_mayores++;
            }
        }
        System.out.println("La suma de los sueldos es: "+contador_suma);
        System.out.println("Hay sueldos "+contador_mayores+ " mayores de 1000");
    }
    
}
