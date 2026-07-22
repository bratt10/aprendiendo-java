package POO.Escuela;

import java.util.ArrayList;

public class Estudiante {
//atributos
    private String nombre;
    private ArrayList<Float> notas;
//constructor

    public Estudiante(String nombre, ArrayList<Float> notas) {
        this.nombre = nombre;
        this.notas = notas;
    }
//gettlers and settelrs
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public ArrayList<Float> getNotas() {
        return notas;
    }
    public void setNotas(ArrayList<Float> notas) {
        this.notas = notas;
    }
    public String toString(){
        return "Nombre: "+nombre+"Las notas son: "+notas;
    }
}