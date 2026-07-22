package POO;

public class ESTATICO {
    private static String frase ="Primera frase";

    public static int sumar(int n1,int n2){
        int suma = n1+n2;
        return suma;
    }
    public static void main(String[] args) {
        System.out.println(ESTATICO.frase);
        System.out.println("La suma es: "+ESTATICO.sumar(4, 3));
    }
}
