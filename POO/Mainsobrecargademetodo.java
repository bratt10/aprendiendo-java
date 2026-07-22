package POO;

public class Mainsobrecargademetodo {
    public static void main(String[] args) {
        Sobrecargademetodos Persona = new Sobrecargademetodos("Bratt", 18);
        Persona.correr();    

        Sobrecargademetodos persona2= new Sobrecargademetodos("1127946127");
        persona2.correr(152);

        Sobrecargademetodos persona3 = new Sobrecargademetodos("Daniela", 19);
        persona3.correr();
        
        Sobrecargademetodos persona4 = new Sobrecargademetodos("16324589");
        persona4.correr(100);
    }
}
