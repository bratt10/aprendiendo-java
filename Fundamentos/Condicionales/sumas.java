
import javax.swing.JOptionPane;

public class sumas {
    public static void main(String[] args) {
        try{
            int num1,num2, suma;
            num1=Integer.parseInt(JOptionPane.showInputDialog("Ingrese numero 1"));
            num2=Integer.parseInt(JOptionPane.showInputDialog("Ingrese numero 2"));
            suma=num1+num2;
            JOptionPane.showMessageDialog(null, "La suma de los numeros es: "+ suma);
          }   catch (NumberFormatException e) {
                // Capturar error si el usuario ingresa un valor no numérico
                JOptionPane.showMessageDialog(null, "Error: Debe ingresar solo números.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        
        
         
    }
    
}
