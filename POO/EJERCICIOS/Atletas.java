package POO.EJERCICIOS;

public class Atletas {
    //atributos
    private int numerodejugador;
    private String nombre;
    private float carrera;
    //metodo constructor
    public Atletas(int numerodejugador, String nombre, float carrera){
        this.numerodejugador=numerodejugador;
        this.nombre=nombre;
        this.carrera=carrera;
    }
    public float getcarrera(){
        return carrera;
    }
    public String mostrardatos(){
        return "El jugador: "+numerodejugador+"\nNombre: "+nombre+"\nCarrera: "+carrera+"\n";

    }

}

