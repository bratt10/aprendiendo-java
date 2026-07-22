
import javax.swing.JOptionPane;

public class condicionlaesejercicio {
    public static void main(String[] args) {
        int numero;
        numero = Integer.parseInt(JOptionPane.showInputDialog(null, "Ingrese un numero entero: "));

        if(numero%10==0){
            JOptionPane.showMessageDialog(null, "El numero "+numero+ " es multiplo de 10","Multiplo de 10",JOptionPane.INFORMATION_MESSAGE);

        }
        else{
            JOptionPane.showMessageDialog(null, "El numero no es multiplo de 10", "Bratt papasito", JOptionPane.ERROR_MESSAGE);
        }
    }
}
