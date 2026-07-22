import java.util.Scanner;
public class while1 {
    public static void main(String[] args) {
    // QUE CUENTE HASTA LA CANTIDAD QUE EL USUARIO DIGA
    Scanner entrada = new Scanner(System.in);
    int numero;
    int i=1;
    System.out.print("Ingrese un numero: ");
    numero = entrada.nextInt();
    if (numero<0) {
        System.out.println("Numero ingresado es negativo");
        }
    else{
        while (numero>=i){
        System.out.println(numero);
        numero--; 
        }
        
    }
    entrada.close();
        }
    
    
}
