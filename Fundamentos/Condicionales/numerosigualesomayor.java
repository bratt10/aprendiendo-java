
import javax.swing.JOptionPane;

public class numerosigualesomayor {
    public static void main(String[] args) {
        int a,b;
        a=Integer.parseInt(JOptionPane.showInputDialog("Ingrese un dato"));
        b=Integer.parseInt(JOptionPane.showInputDialog("Ingrese el segundo numero"));
        if (a<b) {
            JOptionPane.showMessageDialog(null, "El numero "+b+" es mayor que "+a, "Mayor/Menor/Igual", JOptionPane.INFORMATION_MESSAGE);          
        }
        else if(a>b){
            JOptionPane.showMessageDialog(null, "El numero "+a+" es mayor que "+b, "Mayor/Menor/Igual", JOptionPane.INFORMATION_MESSAGE);
        }
        else if(a==b){
            JOptionPane.showMessageDialog(null, "Los numeros son iguales","Mayor/Menor/Igual",JOptionPane.WARNING_MESSAGE);
        }   
    }
}
