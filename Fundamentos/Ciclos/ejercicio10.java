
import javax.swing.JOptionPane;

public class ejercicio10 {
    public static void main(String[] args) {
        int numero, suma=0,contador=1;
            for (int i=1;i<=10;i++){
            numero=Integer.parseInt(JOptionPane.showInputDialog("Ingrese el numero "+(contador++)+":"));
            suma+=numero;
            }
            
        JOptionPane.showMessageDialog(null, "La suma total de los numeros es de: "+suma);    
    }
    
}
