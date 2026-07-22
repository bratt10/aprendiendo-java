package POO.SISTEMADETIENDADEVIVERES;

import java.util.ArrayList;
import java.util.Scanner;
public class Jefe {
    private String nombre;
    private int documento;
    private String contraseña;
    Scanner entrada = new Scanner(System.in);

    public Jefe(String nombre, int documento, String contraseña){
        this.nombre=nombre;
        this.documento=documento;
        this.contraseña=contraseña;
    }
    public String getNombre(){
        return nombre;
    }
    public int getDocumento(){
        return documento;
    }
    public String getContraseña(){
        return contraseña;
    }
    public void IngresarProductos(){
    boolean verificar=false;
    do {
    System.out.println("Bienvenido ingrese para añadir productos");
    System.out.print("Ingrese su documento: ");
    int documentoIngresa=entrada.nextInt();
    entrada.nextLine();
    System.out.print("Ingrese su contraseña: ");
    String contraseñaIngresa=entrada.nextLine();
        if (documentoIngresa==getDocumento() && contraseñaIngresa.equalsIgnoreCase(getContraseña())) {
            verificar=true;
            System.out.println("Bienvenido señor "+nombre);
        }
        else{
            System.out.println("ERROR: INGRESE NUEVAMENTE");
            verificar=false;
        }

    }while(verificar==false);
    
    }
    public void Agregarproductos(ArrayList<Producto> productos){
    String volveralmenu = "no"; 
    while (volveralmenu.equalsIgnoreCase("no")) {
    System.out.print("Cuántos productos va a ingresar: ");
    int cantidadingreso = entrada.nextInt();
    entrada.nextLine();
    for (int i = 1; i <= cantidadingreso; i++) {
    System.out.println("---Ingrese datos del producto que desea agregar---");
    System.out.println("Producto número " + i);
    System.out.print("Ingrese nombre: ");
    String nombrep = entrada.nextLine();
    System.out.print("Ingrese precio: ");
    double preciop = entrada.nextDouble();
    entrada.nextLine(); 
    System.out.print("Ingrese cantidad: ");
    int cantidadp = entrada.nextInt();
    entrada.nextLine(); 
    Producto producto = new Producto(nombrep, preciop, cantidadp);
    productos.add(producto);
    }
    System.out.print("¿Desea volver al menú? (si/no)");
    volveralmenu = entrada.nextLine();
        while (!volveralmenu.equalsIgnoreCase("si") && !volveralmenu.equalsIgnoreCase("no")) {
            System.out.println("ERROR: Ingrese 'si' o 'no'");
            System.out.println("¿Desea volver al menú? (si/no)");
            volveralmenu = entrada.nextLine();
        }
}
entrada.close();
}
}
