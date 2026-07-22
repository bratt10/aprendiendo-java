
import javax.swing.JOptionPane;

public class ejercicio2 {
    public static void main(String[] args) {
        int numero, cuadrado;
        numero=Integer.parseInt(JOptionPane.showInputDialog("Ingrese un numero"));
        while (numero!=0) {
            if (numero>=0) {
                JOptionPane.showMessageDialog(null, "POSITIVO");
                numero=Integer.parseInt(JOptionPane.showInputDialog("Ingrese un numero"));
            } 
            else{
                JOptionPane.showMessageDialog(null, "NEGATIVO");
                numero=Integer.parseInt(JOptionPane.showInputDialog("Ingrese un numero"));
            }

        
        }    
        }
    
}
