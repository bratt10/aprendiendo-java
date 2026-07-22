
import javax.swing.JOptionPane;

public class rapido {
    public static void main(String[] args) {
        int respuesta = JOptionPane.showConfirmDialog(null, 
            "¿Deseas continuar?", 
            "Confirmación", 
            JOptionPane.YES_NO_CANCEL_OPTION, 
            JOptionPane.QUESTION_MESSAGE);
        
        if (respuesta == JOptionPane.YES_OPTION) {
            JOptionPane.showMessageDialog(null, "Elegiste Sí.", "Resultado", JOptionPane.INFORMATION_MESSAGE);
        } else if (respuesta == JOptionPane.NO_OPTION) {
            JOptionPane.showMessageDialog(null, "Elegiste No.", "Resultado", JOptionPane.WARNING_MESSAGE);
        } else if (respuesta == JOptionPane.CANCEL_OPTION) {
            JOptionPane.showMessageDialog(null, "Cancelaste la acción.", "Resultado", JOptionPane.ERROR_MESSAGE);
        }
    }
}

