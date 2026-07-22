
import javax.swing.JOptionPane;

public class ejercicio6 {
    public static void main(String[] args) {
        int numero, suma=0;
        numero=Integer.parseInt(JOptionPane.showInputDialog(null, "Ingrese un numero: " ));
        while (numero!=0) {
            suma+=numero;
            numero=Integer.parseInt(JOptionPane.showInputDialog(null, "Ingrese un numero: " ));        
        }
        JOptionPane.showMessageDialog(null, "La suma de los numeros es de: "+suma);
    }
    
}
