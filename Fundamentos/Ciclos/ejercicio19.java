
import javax.swing.JOptionPane;

public class ejercicio19 {
    public static void main(String[] args) {
        float notas;
        int contador=0,aprobados=0,condicionados=0,suspenso=0;
        for(int i=1;i<=6;i++){
            contador++;
            notas=Float.parseFloat(JOptionPane.showInputDialog("Ingrese la nota "+contador+": "));
            if (notas>0 && notas<=3) {
                suspenso++;
            }
            if (notas==4) {
                condicionados++;
            }
            if (notas>4 && notas<=10) {
                aprobados++;
            }
            }
        
        JOptionPane.showMessageDialog(null, "La cantidad de aprobados es de: "+aprobados+"\n"+"La cantidad en condicionados es de: "+condicionados+"\n"+"La cantidad en suspensos son de: "+suspenso);
    }
}
