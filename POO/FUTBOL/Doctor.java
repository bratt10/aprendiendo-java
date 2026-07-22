package POO.FUTBOL;

public class Doctor extends Persona {
    private String titulacion;
    private int aniosExperiencia;

    public Doctor(String nombre, String apellido, int edad, String titulacion, int aniosExperiencia) {
        super(nombre, apellido, edad);
        this.titulacion = titulacion;
        this.aniosExperiencia = aniosExperiencia;
    }
    @Override
    public String funcion(){
        return nombre + " está curando una lesión. Titulación: " + titulacion;
    }
}

