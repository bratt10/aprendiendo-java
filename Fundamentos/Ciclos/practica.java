
import javax.swing.JOptionPane;

public class practica {
    public static void main(String[] args) {
        int numero,suma=0;
        for(int i=1;i<=10;i++){
            numero=Integer.parseInt(JOptionPane.showInputDialog("Tu edad"));
            suma+=numero;
        }
        JOptionPane.showMessageDialog(null,"La suma de las edades es: "+suma);
    }
    
}
