package POO.Polimorfismo;

public class VehiculoTurismo extends Vehiculo{
    private int nPuertas;
    public VehiculoTurismo(String marca, String modelo, String matricula, int nPuertas){
        super(matricula, marca, modelo);
        this.nPuertas=nPuertas;
    }
    public int getNPuertas(){
        return nPuertas;
    }
    @Override
    public String mostrardatos(){
    return "\nmtricula: "+matricula+"\nmarca: "+marca+"\nmodelo: "+modelo+"Numero de puertas: "+nPuertas;

    }
    
}
