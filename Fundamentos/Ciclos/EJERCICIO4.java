import javax.swing.JOptionPane;
public class EJERCICIO4 {
    public static void main(String[] args) {
        int numeros, contador=0;
        numeros=Integer.parseInt(JOptionPane.showInputDialog("INGRESE UN NUMERO NO NEGATIVO"));
        while (numeros>=0) {
        contador++;
        numeros=Integer.parseInt(JOptionPane.showInputDialog("INGRESE UN NUMERO NO NEGATIVO"));
        }
        JOptionPane.showMessageDialog(null, "La cantidad de numero ingresados es: "+ contador );
                
        
    }

    
}
