import javax.swing.JOptionPane;
public class numero {
    public static void main(String[] args) {
        int numero, dato = 5;
        numero = Integer.parseInt(JOptionPane.showInputDialog("Diligite Su peso: "));
        if (numero==dato) {
            JOptionPane.showMessageDialog(null,"El numero es 5");
        }
        else{
            JOptionPane.showMessageDialog(null, "El numero es diferente a 5");
        }
    }

    
}