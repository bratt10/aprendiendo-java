import javax.swing.JOptionPane;
public class ejercicio3 {
    public static void main(String[] args) {
        int numero;
        String mensaje="";
        numero=Integer.parseInt(JOptionPane.showInputDialog("Ingrese cuantos codigos se mostraran: "));
        if (numero<0) {
        JOptionPane.showMessageDialog(null,"Ingrese por favor un numero par");    
        }
        else{
            for(int i=1;i<=numero;i++){
            mensaje+="SENA 2025-"+i+"\n";
        }
        }
        JOptionPane.showMessageDialog(null, mensaje);
    }
}

