
import javax.swing.JOptionPane;

public class ejercicio7 {
    public static void main(String[] args) {
        int numero, contador=0,suma=0,media;
        numero=Integer.parseInt(JOptionPane.showInputDialog(null, "Ingrese un numero: " ));
        while (numero>0) {
            contador++;
            suma+=numero;
            numero=Integer.parseInt(JOptionPane.showInputDialog(null, "Ingrese un numero: " ));            
        }
        media=suma/contador;
        JOptionPane.showMessageDialog(null, "La media es de "+media);
        
    }
    
}
