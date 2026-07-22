
import java.util.ArrayList;

public class EjemploArrayList {
    public static void main(String[] args) {
        ArrayList<String> frutas = new ArrayList<>();

        frutas.add("Manzana");
        frutas.add("Banana");
        frutas.add("Naranja");

        System.out.println("Frutas:");
        for (String fruta : frutas) {
            System.out.println(fruta);
        }

        frutas.remove("Banana");
        frutas.add("Pera");

        System.out.println("Después de cambios:");
        for (String fruta : frutas) {
            System.out.println(fruta);
        }
    }
}
