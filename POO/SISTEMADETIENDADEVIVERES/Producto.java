package POO.SISTEMADETIENDADEVIVERES;
import java.util.ArrayList;
import java.util.Scanner;
public class Producto {
    Scanner entrada = new Scanner(System.in);
    private String nombre;
    private double precio;
    private int cantidad;

    public Producto(String nombre, double precio, int cantidad){
        this.nombre=nombre;
        this.precio=precio;
        this.cantidad=cantidad;
    }
    public String getNombre(){
        return nombre;
    }
    public double getPrecio(){
        return precio;
    }
    public int getCantidad(){
        return cantidad;
    }
    public void setCantidad(int cantidad){
        this.cantidad=cantidad;
    }
    public String toString(){
        return "Nombre: "+nombre+"|Precio: "+precio+"|Cantidad: "+cantidad;
    }
    public void Verificarlalistadeproductos(ArrayList<Producto>productos, ArrayList<Producto>carrito){
        if (productos.isEmpty()) {
            System.out.println("La lista de productos esta vacia");
            System.out.print("¿Desea volver al menú? (si/no): ");
                String volveralmenu2 = entrada.nextLine();
                if (volveralmenu2.equalsIgnoreCase("si")) {
                } else if (volveralmenu2.equalsIgnoreCase("no")){ 
                }
            }
            else{
                int contador=1;
                for (Producto p : productos) {
                    System.out.println("Producto "+contador++);
                    System.out.println(p);
                    System.out.println("---------------------------------------------"); 
                }
                System.out.println("--------------Elija las opciones-------------\n1. Agregar al carrito\n2. Volver al menu");
                System.out.print("Elegir opcion: ");
                int opcion3=entrada.nextInt();
                entrada.nextLine();
                switch (opcion3) {
                    case 1:
                    String añadirotroproducto = "si";
                    while (añadirotroproducto.equalsIgnoreCase("si")) {
                    System.out.print("¿Qué producto desea agregar (ingrese nombre)? ");
                    String nombrebuscado = entrada.nextLine();
                    boolean encontrado = false;
                    for (Producto p : productos) {
                        if (p.getNombre().equalsIgnoreCase(nombrebuscado)) {
                            System.out.println("--------------Producto--------------");
                            System.out.println("Nombre: " + p.getNombre() +"\nPrecio: " + p.getPrecio() + "\nCantidad disponible: " + p.getCantidad());
                            encontrado = true;
                            System.out.print("¿Cuánta cantidad quiere agregar al carrito? ");
                            int cantidaddeseada = entrada.nextInt();
                            entrada.nextLine(); 
                            if (cantidaddeseada > 0 && cantidaddeseada <= p.getCantidad()) {
                                p.setCantidad(p.getCantidad() - cantidaddeseada);
                                Producto productocarrito = new Producto(p.getNombre(), p.getPrecio(), cantidaddeseada);
                                carrito.add(productocarrito);
                                System.out.println("Producto añadido al carrito.");
                            } else {
                                System.out.println("Cantidad inválida. No hay suficiente stock.");
                            }
                            break; 
                        }
                    }
                    if (!encontrado) {
                        System.out.println("Producto no encontrado.");
                    }
                    System.out.print("¿Quiere añadir otro producto? (si/no): ");
                    añadirotroproducto = entrada.nextLine();
                    while (!añadirotroproducto.equalsIgnoreCase("si") && !añadirotroproducto.equalsIgnoreCase("no")) {
                        System.out.println("Respuesta no válida. Ingrese 'si' o 'no': ");
                        añadirotroproducto = entrada.nextLine();
                    }
                    }
                            break;
                
                            default:
                            break;
                
        }

            }
            }
        public void carritodecompras(ArrayList<Producto>carrito,ArrayList<Producto>productos){
            if (carrito.isEmpty()) {
                System.out.println("El carrito de compras esta vacio");
            }
            else{
                double suma=0;
                for (Producto car : carrito) {
                System.out.println(car);
                double total=car.getPrecio()*car.getCantidad();
                System.out.println(("Total: "+total));
                suma += total;
                System.out.println("--------------------------------------------"); 
            }
                System.out.println("Cantidad total a pagar es de: "+suma);
                System.out.println("");
                System.out.println("-----Opciones a la elegir en su compra------\n1. Comprar\n2. Volver al menu");
                System.out.print("Elegir Opcion: ");
                int opcioncompra=entrada.nextInt();
                System.out.println("--------------------------------------------"); 
                switch (opcioncompra) {
                    case 1:
                        System.out.println("----------------HAS COMPRADO----------------");
                        for(Producto car: carrito){
                        System.out.println(car);
                        System.out.println("--------------------------------------------"); 
                        }
                        System.out.println("Cantidad total que has pagado: "+suma);
                        carrito.clear();
                        System.out.println("");
                        break;
                    case 2:
                    String volveralmenu=null;
                    System.out.println("¿Desea volver al menú? (si/no)");
                    volveralmenu = entrada.nextLine();
                    while (!volveralmenu.equalsIgnoreCase("si")||volveralmenu.equalsIgnoreCase("no")) {
                    if (volveralmenu.equalsIgnoreCase("si")) {
                    } else if (volveralmenu.equalsIgnoreCase("no")) {
                    } else {
                        System.out.print("ERROR: INGRESE (SI/NO): ");
                        volveralmenu = entrada.nextLine();
                    }    
                    }
                    default:
                        break;
                }
            }
        entrada.close();
        }
}


