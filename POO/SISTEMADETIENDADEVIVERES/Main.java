package POO.SISTEMADETIENDADEVIVERES;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
    ArrayList<Producto> productos = new ArrayList<>();
    ArrayList<Producto> carrito = new ArrayList<>();
    
    int elegirOpcion;
    boolean validar = true;
    Jefe jefe = new Jefe ("Bratt Diaz", 1127946127, "BrattPapasito");
    Producto productos1 = new Producto(null, 0, 0);
    do {
        Scanner entrada = new Scanner(System.in);
        System.out.println("---------------------MENU-------------------\n1. Agregar productos(debe ser administrador)\n2. Lista de productos disponibles\n3. Carrito de compras\n4. Salir");
        System.out.print("Elige la opción: ");
        elegirOpcion = entrada.nextInt();   
        entrada.nextLine();
        switch (elegirOpcion) {
            case 1: 
                jefe.IngresarProductos();
                jefe.Agregarproductos(productos);
                break;
            case 2:
            System.out.println("-----------------PRODUCTOS-------------------");
            productos1.Verificarlalistadeproductos(productos, carrito);                
             
            break;
            case 3:
            System.out.println("-------------CARRITO DE COMPRAS-------------");
            productos1.carritodecompras(carrito, productos);
            break;
            case 4:
            System.out.println("Saliendo del sistema");
            validar=false;
            break;
            default:
                System.out.println("Opción no válida.");
                break;
        }
    } while (validar);
entrada.close();
}
}
