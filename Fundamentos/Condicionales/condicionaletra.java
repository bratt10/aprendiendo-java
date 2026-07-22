import javax.swing.JOptionPane;
public class condicionaletra {
    public static void main(String[] args) {
    char letra;
    letra =JOptionPane.showInputDialog("Diligite una letra").charAt(0);
    if (Character.isUpperCase(letra)){
        JOptionPane.showMessageDialog(null, "La letra es mayuscula", "Letra",JOptionPane.INFORMATION_MESSAGE);
    }
    else{
        JOptionPane.showMessageDialog(null,"La letra es miniscula","letra",JOptionPane.INFORMATION_MESSAGE);
    }
    }
    
}
