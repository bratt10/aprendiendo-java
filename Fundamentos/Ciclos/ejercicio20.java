
import javax.swing.JOptionPane;

public class ejercicio20 {
    public static void main(String[] args) {
        int sueldos, sueldoActual, maxSueldo;

        sueldos = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el número de sueldos a comparar:"));
        maxSueldo = Integer.parseInt(JOptionPane.showInputDialog("Ingrese sueldo 1:"));

        for (int i = 1; i < sueldos; i++) {
            sueldoActual = Integer.parseInt(JOptionPane.showInputDialog("Ingrese sueldo " + (i + 1) + ":"));

            if (sueldoActual > maxSueldo) {
                maxSueldo = sueldoActual; 
            }
        }

        JOptionPane.showMessageDialog(null, "El sueldo máximo es: " + maxSueldo);
    }
}
