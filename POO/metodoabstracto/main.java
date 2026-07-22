package POO.metodoabstracto;

public class main {
    public static void main(String[] args) {
        Planta nuevaPlanta = new Planta();
        AnimalCarnivoro animalC = new AnimalCarnivoro();
        Animalherbivoro animalH = new Animalherbivoro();
        animalH.alimentarse();
        animalC.alimentarse();
        nuevaPlanta.alimentarse();
    }   
}
