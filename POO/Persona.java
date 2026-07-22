package POO;

public class Persona{ 
    //Atributos
    String nombre;
    int edad;
    //Metodos constructores
    public Persona(String nombre,int edad){
        this.nombre=nombre;
        this.edad=edad;
    }
    public void mostrardatos(){
        System.out.println("El nombres es: " +nombre);
        System.out.println("La edad es:"+edad);
    }
}
