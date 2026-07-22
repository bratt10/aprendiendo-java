import javax.swing.JOptionPane;
public class ejercicio5 {
    public static void main(String[] args) {
        int  numero,aleatorio, contador=0;
         
        aleatorio= (int)(Math.random()*100);
        do{
            numero = Integer.parseInt(JOptionPane.showInputDialog("Diligite un numero: "));
            if (aleatorio>numero) {
                System.out.print("Diligite un numero mayor\n");
            }
            else {
                System.out.print("Diligite numero menor\n");
            }
            contador++;
        }while(numero!=aleatorio);
        System.out.println("Adivinaste los numeros en "+contador+" intentos");
    }
    
}
