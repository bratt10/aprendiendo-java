import javax.swing.JOptionPane;
public class casenota {
    public static void main(String[] args) {
        int nota;
        nota= Integer.parseInt(JOptionPane.showInputDialog("Ingrese una nota "));
        // 0-2: suficiente 3-5: bien 6-7: bien 8-9:Notable 10:sobresaliente
        switch (nota) {
            case 0:
            case 1:
            case 2: JOptionPane.showMessageDialog(null, "INSUFICIENTE");
            break;
            case 3:
            case 4:
            case 5: JOptionPane.showMessageDialog(null, "SUFICIENTE");
            break;
            case 6:
            case 7: JOptionPane.showMessageDialog(null,"BIEN");
            break;
            case 8:
            case 9: JOptionPane.showMessageDialog(null, "NOTABLE");
            break;
            case 10: JOptionPane.showMessageDialog(null, "SOBRESALIENTE");
            break; 
            default: JOptionPane.showMessageDialog(null, "NOTA FUERA DE RANGO");
                break;
        }
    }   

    
}
