package Ciclos;

import javax.swing.JOptionPane;

public class ejercicio8 {
    public static void main(String[] args) {
        int numero;
        numero=Integer.parseInt(JOptionPane.showInputDialog(null, "Ingrese un numero: " ));
        for(int i=1; i<=numero;i++)
        System.out.println(i);
        }
    
}
