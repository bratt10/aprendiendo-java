
import javax.swing.JOptionPane;



public class busqueda_arreglo {
    public static void main(String[] args) {
        int [] numero={4,5,2,1,3};
        int dato;
        boolean band=false;
        dato=Integer.parseInt(JOptionPane.showInputDialog("Ingrese el dato que desea buscar"));
   
        int i=0;
        while (i<5 && band==false) {
            if (numero[i]==dato) {
                band=true;
            }            
            i++;
        }
        if (band==false) {
            JOptionPane.showMessageDialog(null,"No sea ha encontrado el numero");
            
        }
        else{
            JOptionPane.showMessageDialog(null, "El numero encontrado en la posicion "+(i-1));
        }
    }
    
}
