package POO.PROGRAMA;

public class Rectangulo extends Poligono{
    private Double lado1;
    private double lado2;

    public Rectangulo(double lado1, double lado2){
        super(2);
        this.lado1=lado1;
        this.lado2=lado2;
    }
    public double getLado1(){
        return lado1;
    }

    public double getLado2(){
        return lado2;
    }
    @Override
    public String toString(){
        return "Rectangulo: "+ super.toString()+"\nLado uno: "+lado1+"\nLado dos: "+lado2;
    }
    @Override
    public double area(){
        return lado1*lado2; 
    }
    
}
