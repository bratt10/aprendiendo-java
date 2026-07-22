
import javax.swing.JOptionPane;

public class ejercicio3 {
        public static void main(String[] args) {
        int numero, cuadrado;
        numero=Integer.parseInt(JOptionPane.showInputDialog("Ingrese un numero"));
        while (numero!=0) {
            if (numero%2==0) {
                JOptionPane.showMessageDialog(null, "PAR");
                numero=Integer.parseInt(JOptionPane.showInputDialog("Ingrese un numero"));
            } 
            else{
                JOptionPane.showMessageDialog(null, "IMPAR");
                numero=Integer.parseInt(JOptionPane.showInputDialog("Ingrese un numero"));
            }

        
        }    
        }
    

    
}
