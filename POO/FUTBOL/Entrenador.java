package POO.FUTBOL;

public class Entrenador extends Persona {
    private String estrategia;

    public Entrenador(String nombre, String apellido, int edad, String estrategia){
        super(nombre, apellido, edad);
        this.estrategia=estrategia;
    }
    public String getEstrategia(){
        return estrategia;
    }
    @Override
    public String funcion(){
        return "El entrenador: "+nombre+" \nesta entrenando con una estrategia "+estrategia;
    }
    public void entrevista(){
        System.out.println("El entrenador "+nombre+" esta dando una entrevista entre esas le preguntaron su edad de "+edad);
    }
    
}
