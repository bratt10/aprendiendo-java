
import javax.swing.JOptionPane;

public class ejercicio9 {
    public static void main(String[]args){
        int dia,mes, año;
        dia=Integer.parseInt(JOptionPane.showInputDialog("Diligite un dia:"));
        mes=Integer.parseInt(JOptionPane.showInputDialog("Diligite el mes:"));
        año=Integer.parseInt(JOptionPane.showInputDialog("Diligite el año:"));
        if((dia>=1) && (dia<=30)){
            if((mes>=1) && (mes<=12)){
                if ((año != 0)) {
                    JOptionPane.showMessageDialog(null, "La fecha es correcta");    
              
                }
                else{
                    JOptionPane.showMessageDialog(null, "La fecha del año es incorrecta");    
          
                }

            } 
            else{
                JOptionPane.showMessageDialog(null, "La fecha del mes es incorrecta");    
            }
        }
        else{
            JOptionPane.showMessageDialog(null, "La fecha del dia es incorrecta");
        }
    }

}