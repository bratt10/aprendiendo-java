
public class ejercicio11 {
    public static void main(String[] args) {
        int producto=1, numero;
        for (int i=1;i<=10;i+=2){
            producto*=i;
            System.out.println(i);
        }
        System.out.println("El producto de los 10 primeros numeros impares es: "+producto);
    }
}
