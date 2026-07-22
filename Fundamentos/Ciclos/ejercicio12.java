
import javax.swing.JOptionPane;

public class ejercicio12 {
    public static void main(String[] args) {
        int numero, multiplicacion=1;
        numero=Integer.parseInt(JOptionPane.showInputDialog("Ingrese el numero que quiera calcular el factorial"));
        for(int i=numero;i>=1;i--){
            System.out.print(i+" X ");
            multiplicacion*=i;
        }
        System.out.print("\nEl factorial es: "+multiplicacion);
            
        
    }
    
}
