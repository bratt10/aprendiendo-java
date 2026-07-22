package POO;
    public class Coche{
        String color;
        String marca;
        int km;
        //metodo
        public static void main(String[] args) {
            Coche coche1= new Coche();
            coche1.color="Blanco";
            coche1.marca="Audi";
            coche1.km=0;
            System.out.println("El color del coche 1 es: "+coche1.color);
            System.out.println("La marca del coche 1 es: "+coche1.marca);
            System.out.println("El Kilometraje del coche es: "+coche1.km);
            
            Coche coche2 = new Coche();
            coche2.color="Negro";
            coche2.marca="Mustang";
            coche2.km=120;
            System.out.println("El color del coche 2 es de: "+coche2.color);
            System.out.println("La marca del coche 2 es de: "+coche2.marca);
            System.out.println("El Kilometraje del coche 2 es de: "+coche2.km);
        }
    }

    

