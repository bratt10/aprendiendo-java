package POO.Polimorfismo;

public class VehiculoFurgoneta extends Vehiculo {
    private int carga;
    public VehiculoFurgoneta(String matricula, String marca, String modelo, int carga) {
        super(matricula, marca, modelo);
        this.carga=carga;
    }
    public int getCarga(){
        return carga;
    }

    public String mostrardatos(){
    return "\nmtricula: "+matricula+"\nmarca"+marca+"\nmodelo"+modelo+"Carga: "+carga;

    }
    
}
