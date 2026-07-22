package POO;

public class ENCAPSULAMIENTO_CLASE2 {
    public static void main(String[] args) {
        ENCAPSULAMIENTO_CLASE1  objeto1 = new ENCAPSULAMIENTO_CLASE1();
        objeto1.SETnombre("Bratt");
        objeto1.setedad(18);
        System.out.println("Su nombre es "+objeto1.GETnombre()+" y la edad es: "+objeto1.Getedad());

    
        ENCAPSULAMIENTO_CLASE1  objeto2 = new ENCAPSULAMIENTO_CLASE1();
        objeto2.SETnombre("Frank");
        objeto2.setedad(22);
        System.out.println("El nombre es: "+objeto2.GETnombre()+" y su edad es "+objeto2.Getedad());
    }        
}
