import javax.swing.JOptionPane;
//pida que ingrese N cantidad de numeros y que diga cual numero es mayor
public class practica3 {
    public static void main(String[] args) {
        int numero,maxnumero,numeros=0;
        numero=Integer.parseInt(JOptionPane.showInputDialog("Ingrese la cantidad de numeros que va pedir: "));
        maxnumero=Integer.parseInt(JOptionPane.showInputDialog("Ingrese el 1 numero: "));
        for(int i=2;i<=numero;i++){
            numeros=Integer.parseInt(JOptionPane.showInputDialog("Ingrese el " +i+ " numero: "));
        if (maxnumero<numeros) {
            maxnumero=numeros;
        }
        }
        JOptionPane.showMessageDialog(null, "El numero mayor es: "+ maxnumero);
    }
    
}
