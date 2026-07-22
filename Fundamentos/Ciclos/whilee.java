
import java.util.Scanner;

public class whilee {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        String contraseña,contraseñaconfirmar;
        boolean confirmar=false;
        int i=3;
        System.out.print("GUARDE SU CONTRASEÑA: ");
        contraseña=entrada.nextLine();
        do{
            System.out.print("Confirme su contraseña: ");
            contraseñaconfirmar=entrada.nextLine();
            if (contraseñaconfirmar.equals(contraseña)) {
                System.out.println("Su contraseña es correcta");
                confirmar=true;

                break;
            }
            else{
                i--;
                if (i > 0) {
                    System.out.println("Contraseña incorrecta. Intentos restantes: " + i);
                }
            }

        }while(i>0);
        if (confirmar==false) {
            System.out.println("Ha sido bloqueado");            
        }
     entrada.close();
     }
    
}
