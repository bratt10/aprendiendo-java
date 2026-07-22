package POO.Sobreescribir;

public class Imprimir {
    public static void main(String[] args) {
        Animal animal = new Animal();
        animal.comer();
        Humani humano = new Humani();
        humano.comer();
        Perro perro = new Perro();
        perro.comer(); 
    }
    
}
