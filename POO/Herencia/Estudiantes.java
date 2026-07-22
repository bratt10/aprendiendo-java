package POO.Herencia;

public class Estudiantes extends Persona {
    private float notafinal;
    private int CodigoEstudiantes;
    
    public Estudiantes(String nombre, String apellido, int edad, int CodigoEstudiante, float notafinal){
        super(nombre,apellido,edad);
        this.CodigoEstudiantes=CodigoEstudiante;
        this.notafinal=notafinal;
    }
    public void mostrardatos(){
        System.out.println("Nombre: "+getNombre()+"\nApellido: "+getApellidos()+"\nEdad: "+getEdad()+"\nCodigo Estudiante: "+CodigoEstudiantes+"\nNota Final: "+notafinal);
    }
}
