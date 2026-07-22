import javax.swing.JOptionPane;
public class ejercicio13 {
    public static void main(String[] args) {
        final int dinero=1000;
        int opcion;
        float ingreso,saldoactual,retiro;
    opcion= Integer.parseInt(JOptionPane.showInputDialog(null,"*--CAJERO AUTOMATICO--*\n"
    + "1. Ingresar dinero a la cuenta\n"
    + "2. Retirar dinero de la cuenta\n"
    + "3. Salir"));
    switch (opcion) {
        case 1: ingreso=Float.parseFloat(JOptionPane.showInputDialog(null,"Diligite la cantidad que desea agregar"));
            saldoactual=dinero+ingreso;
            JOptionPane.showMessageDialog(null,"Su dinero actual es de: "+saldoactual);
        break;
            case 2: retiro=Float.parseFloat(JOptionPane.showInputDialog(null,"Diligite la cantidad que desea retirar"));
        if (retiro>dinero) {
            JOptionPane.showMessageDialog(null,"Su cuenta no tiene saldo suficiente para el retiro");        
        }
        else{
            saldoactual=dinero-retiro;
            JOptionPane.showMessageDialog(null, "Dinero en cuenta: "+saldoactual);

        }
        break;
        case 3: break;
        default: JOptionPane.showMessageDialog(null, "Ingreso una opcion equivocada", null, opcion);
            break;
    }
 }
    
}
