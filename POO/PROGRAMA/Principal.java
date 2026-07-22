package POO.PROGRAMA;
import java.util.Scanner;
import java.util.ArrayList;

public class Principal {
    static ArrayList<Poligono>poligono=new ArrayList<>();
    static Scanner entrada = new Scanner(System.in);
    public static void main(String[] args) {
        llenarpoligono();
        mostrarresultado();


         
    }
    public static void llenarpoligono(){
        int opcion;
        String respuesta;
        do {
            do {
            System.out.println("Digite que poligino desea\n1. Triangulo\n2. Rectangulo");
            System.out.print("Opcion");
            opcion=entrada.nextInt();
            } while (opcion<1||opcion>2);
            switch (opcion) {
                case 1:
                llenartriangulo();
                    break;
                case 2:
                llenarrectangulo();
                    break;
                default:
                    break;
            }
            
            System.out.println("Desea introducir otro poligono(si/no)");
            respuesta=entrada.nextLine();

        } while (respuesta.equalsIgnoreCase("si"));
    }

public static void llenartriangulo(){
    double lado1,lado2,lado3;
    System.out.println("Digite lado uno del triangulo");
    lado1=entrada.nextDouble();
    System.out.println("Digite lado dos del triangulo");
    lado2=entrada.nextDouble();
    System.out.println("Digite lado tres del triangulo");
    lado3=entrada.nextDouble();
    entrada.nextLine();
    Triangulo triangulo =new Triangulo(lado1, lado2, lado3); 
    
    poligono.add(triangulo);


}
public static void llenarrectangulo(){
    double lado1,lado2;
    System.out.println("Diligite lado uno del rectangulo");
    lado1=entrada.nextDouble();
    System.out.println("Diligite lado dos del rectangulo");
    lado2=entrada.nextDouble();
    entrada.nextLine();

    Rectangulo rectangulo = new Rectangulo(lado1, lado2);
    poligono.add(rectangulo);
}
public static void mostrarresultado(){
    for(Poligono poli: poligono){
        System.out.println(poli.toString());
        System.out.println("Area es igual a: "+poli.area());
        System.out.println("");
    }
entrada.close();
}
}
