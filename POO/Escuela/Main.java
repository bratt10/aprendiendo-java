package POO.Escuela;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static ArrayList<Float> promedios = new ArrayList<>();
    public static ArrayList<String> nombres = new ArrayList<>();

    static Scanner entrada = new Scanner(System.in);

    public static void main(String[] args) {
        ArrayList<Estudiante> estudi = pedirDatos();
        calcularPromedio(estudi);
        buscarEstudianteMejorPromedio();
    }

    public static ArrayList<Estudiante> pedirDatos() {
        System.out.print("Cuantos estudiantes son: ");
        int numeroestudiante = entrada.nextInt();
        entrada.nextLine();
        System.out.print("Cuantas notas se van a ingresar: ");
        int numeroNotas = entrada.nextInt();
        entrada.nextLine();

        ArrayList<Estudiante> estudiantes = new ArrayList<>();

        for (int i = 0; i < numeroestudiante; i++) {
            System.out.print("Ingrese el nombre del estudiante - " + (1 + i) + ": ");
            String nombre = entrada.nextLine();

            ArrayList<Float> notasEstudiante = new ArrayList<>();
            for (int j = 0; j < numeroNotas; j++) {
                System.out.print("Ingrese la Nota - " + (1 + j) + ": ");
                float nota = entrada.nextFloat();
                entrada.nextLine();
                notasEstudiante.add(nota);
            }
            Estudiante e = new Estudiante(nombre, notasEstudiante);
            estudiantes.add(e);
        }
        return estudiantes;
    }

    public static void calcularPromedio(ArrayList<Estudiante> estudiantes) {
        for (Estudiante e : estudiantes) {
            float suma = 0;
            for (Float n : e.getNotas()) {
                suma += n;
            }
            float promedio = suma / e.getNotas().size();
            promedios.add(promedio);
            nombres.add(e.getNombre());
        }

        System.out.print("De cuál estudiante quiere conocer su promedio: ");
        String elegido = entrada.nextLine().trim();

        for (Estudiante e : estudiantes) {
            if (e.getNombre().equalsIgnoreCase(elegido)) {
                float suma = 0;
                for (Float n : e.getNotas()) {
                    suma += n;
                }
                float promedio = suma / e.getNotas().size();
                System.out.println("El estudiante " + elegido + " tiene un promedio de: " + promedio);
                break;
            }
        }
    }

    public static void buscarEstudianteMejorPromedio() {
        float max = promedios.get(0);
        int indice = 0;
        for (int i = 1; i < promedios.size(); i++) {
            if (promedios.get(i) > max) {
                max = promedios.get(i);
                indice = i;
            }
        }

        System.out.println("El estudiante con mejor promedio es: " + nombres.get(indice)+ " con un promedio de: " + max);
    entrada.close();
    }
}
