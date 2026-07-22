package Arreglos;
import java.util.ArrayList;
import java.util.Iterator;
public class lenguajes {
    public static void main(String[] args) {
        ArrayList<String> lenguajes = new ArrayList<>();
        lenguajes.add("PHP");
        lenguajes.add("Java");
        lenguajes.add("C++");
        lenguajes.add("Python");

        Iterator<String> it = lenguajes.iterator();
        while (it.hasNext()) {
            String lenguajeActual = it.next(); 
            System.out.println(lenguajeActual);
            if (lenguajeActual.equals("PHP")) {
                it.remove();
            }
        }
        System.out.println(lenguajes);
    }
}