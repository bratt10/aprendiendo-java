package POO;

public class metodosoperacion {
    //Atributos

    int suma;
    int multiplicacion;
    int division;
    int resta;
    //metodos
    //metodo para sumar 
    public void sumar(int numero1,int numero2){
        suma= numero1+numero2;
    }
     
    //metodo resta
    public void resta(int numero1, int numero2){
        resta=numero1-numero2;
    }
    //metodo multiplicacion
    public void multiplicacion(int numero1, int numero2){
        multiplicacion=numero1*numero2;
    }
    //metodo division
    public void division(int numero1, int numero2){
        division=numero1/numero2;
    }
    public void mostraresultados(){
        System.out.println("la suma es: "+suma);
        System.out.println("la resta es: "+resta);
        System.out.println("la multiplicacion es: "+multiplicacion);
        System.out.println("la division es: "+division);
    }
    
}
