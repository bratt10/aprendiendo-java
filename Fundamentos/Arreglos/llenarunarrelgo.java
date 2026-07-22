
import javax.swing.JOptionPane;
import java.util.Scanner;
public class llenarunarrelgo {
    public static void main(String[]args){
        Scanner entrada =new Scanner(System.in);
        int elementos;    
        elementos= Integer.parseInt(JOptionPane.showInputDialog("Diligite la cantidad de el arreglo: "));
        char[] letras = new char[elementos];
        System.out.println("Diligite los elementos del arreglos: ");
        for (int i=0;i<elementos;i++){
            System.out.print((i+1)+" Digite un caracter:" );
            letras[i]=entrada.next().charAt(0);
        
        }
        System.out.println("\n Los caracteres del arreglos son: ");
        for(int i=0;i<elementos;i++){
            System.out.println(letras[i]+"");

     
       }
       entrada.close();
    }
    
}
