
import javax.swing.JOptionPane;

public class ejercicio21 {
    public static void main(String[] args) {
        int numero,negativos=0;
        for(int i=1;i<=10;i++){
            numero=Integer.parseInt(JOptionPane.showInputDialog("Ingrese"+i+" numero: " ));
            
            if (numero<0) {
                negativos++;
            }
        }
        JOptionPane.showMessageDialog(null, "Se ha intrucido "+negativos+" negativos");
    }
    
}
