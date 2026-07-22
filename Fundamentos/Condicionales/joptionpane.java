import javax.swing.JOptionPane;
public class joptionpane {
    public static void main(String[] args) {
        int peso;
        peso = Integer.parseInt(JOptionPane.showInputDialog("Ingrese su peso corporal en kg: "));       
        if (peso<=60 && peso>=40) {
            JOptionPane.showMessageDialog(null,"Aloh Flacow");
        }
        else if (peso<=70 && peso>=61) {
            JOptionPane.showMessageDialog(null, "Brazo de 35");      
        }
        else if (peso>71 && peso<110) {
            JOptionPane.showMessageDialog(null,"EL DIABLO LOCO ESTAS GRANDE");      
        }
        else {
            JOptionPane.showMessageDialog(null, "ERROR: LA EDAD INGRESADA ES INCORRECTA");
        }
     }
    
}
