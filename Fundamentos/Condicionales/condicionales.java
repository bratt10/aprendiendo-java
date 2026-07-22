import javax.swing.JOptionPane;
public class condicionales {
    public static void main(String[] args) {
    int horastrabajo, horasextras, pagototal;
    horastrabajo = Integer.parseInt(JOptionPane.showInputDialog("Ingrese su horas trabajadas"));
    if (horastrabajo<=40) {
        pagototal=(horastrabajo*16);
        JOptionPane.showMessageDialog(null,"El salario es de "+pagototal, "SALARIO", JOptionPane.INFORMATION_MESSAGE);
    }
    else if (horastrabajo>40) {
        horasextras = Integer.parseInt(JOptionPane.showInputDialog("Ingrese su horas extras"));
        horasextras=(horastrabajo*16)+(horasextras*20);
        JOptionPane.showMessageDialog(null, "El pago total mas las horas extras es de: "+horasextras, "salario", JOptionPane.INFORMATION_MESSAGE);
    }
     }
 }