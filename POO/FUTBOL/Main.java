package POO.FUTBOL;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Futbolista futbolista = new Futbolista("Bratt", "Diaz", 18, 7, "Delantero");
        Futbolista futbolista2 = new Futbolista("Frank", "Diaz", 21, 15, "Defensa");
        Entrenador entrenador = new Entrenador("Roberto", "Rodriguez", 45, "Jugar en el control de pelota");
        Doctor doctor = new Doctor("Rimaro", "Laguerta", 56, "Fisioterapeuta", 20);
        int opcion;
        Scanner entrada = new Scanner(System.in);
        do{
            System.out.println("\n--- MENÚ ---");
            System.out.println("1. Viaje de equipo");
            System.out.println("2. Entrenamiento");
            System.out.println("3. Partido de fútbol");
            System.out.println("4. Planificar entrenamiento");
            System.out.println("5. Entrevista");
            System.out.println("6. Curar lesión");
            System.out.println("0. Salir");
            System.out.print("Elige una opción: ");
            opcion=entrada.nextInt();
            System.out.println("");
            switch (opcion) {
                case 1:
                System.out.println(futbolista.funcion());
                System.out.println(futbolista2.funcion());
                break;
                case 2: 
                futbolista.entrenamiento();
                break;
                case 3:
                futbolista.jugarpartido();
                case 4:
                System.out.println(entrenador.funcion()); 
                break;
                case 5:
                entrenador.entrevista();
                break;
                case 6:
                System.out.println(doctor.funcion());
                break;
                default:
                System.out.println("ERROR: Ingrese Opcion valida");
                    break;
            }
        }while(opcion!=0);
        
    entrada.close();
    }
    
}
