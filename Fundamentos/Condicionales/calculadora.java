import javax.swing.JOptionPane;
public class calculadora {
    public static void main(String[] args) {
    int numero1,numero2,suma,resta,div,mult;
    char operacion;
    numero1=Integer.parseInt(JOptionPane.showInputDialog("Ingrese un numero"));
    numero2=Integer.parseInt(JOptionPane.showInputDialog("Ingrese un numero"));
    
    operacion=JOptionPane.showInputDialog("Ingrese la operacion que desea realizar").charAt(0);

    switch (operacion) {
        case 'S':
        case 's': suma = numero1 + numero2;
                  JOptionPane.showMessageDialog(null, "La suma es: "+ suma , null, operacion);
            break;
        case 'r':
        case 'R': resta = numero1 - numero2;
                    JOptionPane.showMessageDialog(null,"La resta es de: "+ resta);
        break;
        case 'P':
        case 'p':
        case 'M':
        case 'm': mult=numero1*numero2;
                    JOptionPane.showMessageDialog(null, "La multiplicacion es de: "+mult);
        break;
        case 'D':
        case 'd': div= numero1/numero2;
                    JOptionPane.showMessageDialog(null, "La division es de: "+div);
        default: JOptionPane.showMessageDialog(null, "Ingrese una operacion correcta (S,R,M,D)");
            break;
    }
    
    }

    
}
