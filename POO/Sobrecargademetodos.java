package POO;

public class Sobrecargademetodos {
    //atributos 
    String nombre;
    int edad;
    String DNI;
    //metodos
    public Sobrecargademetodos(String nombre, int edad){
        this.nombre=nombre;
        this.edad=edad;
    }
    public Sobrecargademetodos(String DNI){
        this.DNI=DNI;    }

    public void correr(){
        System.out.println("Soy "+nombre+" tengo "+edad+" años y estoy corriendo un maraton");

    }
    public void correr(int km){
        System.out.println("he corrido "+km+" Kilometros");
    }
    
    }
