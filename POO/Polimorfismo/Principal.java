package POO.Polimorfismo;

public class Principal {
    public static void main(String[] args) {
        Vehiculo misvehiculos[]=new Vehiculo[4];

        misvehiculos[0] =new Vehiculo("Gh67", "Ferrari", "AH8");
        misvehiculos[1] = new VehiculoTurismo("audi", "P14", "76HJ", 4);
        misvehiculos[2]= new VehiculoDeportivo("45GH", "Toyota", "CODE", 500);
        misvehiculos[3]= new VehiculoFurgoneta("GI8", "toyota", "J9", 2000);
        
        for(Vehiculo vehiculos: misvehiculos){
            System.out.println(vehiculos.mostrardatos());
            
        }
    }   
    
}
