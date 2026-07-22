package POO.EJERCICIOS;

public class EJERCICIO3 {
    private String marca;
    private String modelo;
    private float precio;
    //metodo constructor
    public EJERCICIO3(String marca,String modelo,float precio){
        this.marca=marca;
        this.modelo=modelo;
        this.precio=precio;
    }
    public float getprecio(){
        return precio;
    }
    public String mostrardatos(){
        return "Marca: "+marca+"\nModelo: "+modelo+"\nPrecio: "+precio+"\n";
    }

}
