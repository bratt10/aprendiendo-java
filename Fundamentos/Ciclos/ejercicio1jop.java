
import javax.swing.JOptionPane;

public class ejercicio1jop {
    public static void main(String[] args) {
        int numero, cuadrado;
        numero=Integer.parseInt(JOptionPane.showInputDialog("Ingrese un numero"));
        while (numero>=0) {
            cuadrado = (int)Math.pow(numero, 2);
            JOptionPane.showMessageDialog(null, "El numero que ingresaste fue "+numero+ " y su cuadrado "+cuadrado);
            numero=Integer.parseInt(JOptionPane.showInputDialog("Ingrese un numero"));
        }
    }
    
}
