package POO.FUTBOL;

public abstract class Persona {
    protected String nombre;
    protected String apellido;
    protected int edad;
    
    public Persona(String nombre, String apellido, int edad){
        this.nombre=nombre;
        this.apellido=apellido;
        this.edad=edad;
    }
    public String getNombre(){
        return nombre;
    }
    public String getApellido(){
        return apellido;
    }
    public int getEdad(){
        return edad;
    }
    public void entrevista() {
        System.out.println(nombre + " " + apellido + " está dando una entrevista.");
    }
    @Override
    public String toString(){
        return "Nombre: "+nombre+"\nApellido: "+apellido+"\nEdad: "+edad;
    }

    public abstract String funcion();
}
