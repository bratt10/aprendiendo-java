package POO.FUTBOL;

public class Futbolista  extends Persona{
    private int dorsal;
    private String posicion;
    public Futbolista(String nombre, String apellido, int edad, int dorsal, String posicion){
        super(nombre, apellido, edad);
        this.dorsal=dorsal;
        this.posicion=posicion;
    } 
    public int getDorsal(){
        return dorsal;
    }
    public String getPosicion(){
        return posicion;
    }
    @Override
    public String toString(){
        return "Dorsal: "+dorsal+"\nPosicion: "+posicion;
    }
    @Override
    public String funcion(){
        return nombre+""+" "+ apellido+" Esta viajando con el equipo";
    }
    public void entrenamiento(){
        System.out.println(nombre+" "+" "+apellido+" esta entrenando como "+posicion);
    } 
    public void jugarpartido(){
        System.out.println(nombre +""+" "+ apellido+" esta jugando el dorsal numero: "+dorsal);
    }
}
