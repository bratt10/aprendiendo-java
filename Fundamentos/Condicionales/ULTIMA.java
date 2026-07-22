
import javax.swing.JOptionPane;
public class ULTIMA{
    public static void main(String[]args){
       //informacion sobre que es un musculo, hipertrofia, fuerza, comida
        String elegir;
        elegir= JOptionPane.showInputDialog("¿De que tema te interesa conocer?\n"
        + "Musculo\n"
        + "Hipertrofia\n"
        + "Fuerza\n"
        + "Comida");
        elegir = elegir.toLowerCase();
        switch (elegir) {
            case "musculo":
            JOptionPane.showMessageDialog(null,"MUSCULO\n"
            +"Un músculo es un tejido del cuerpo compuesto por fibras capaces de contraerse y generar movimiento.\n" 
            +"Los músculos pueden clasificarse en tres tipos: \n"
            + "Músculo esquelético: Se une a los huesos y permite el movimiento voluntario. \n"
            + "Músculo liso: Se encuentra en órganos internos (intestinos, vasos sanguíneos) y su movimiento es involuntario. \n"
            + "Músculo cardíaco: Forma el corazón y permite su contracción rítmica.", "MUSCULO", JOptionPane.INFORMATION_MESSAGE);
            break;
            case "hipertrofia":
            JOptionPane.showMessageDialog(null, "HIPERTROFIA\n"
            +"La hipertrofia muscular es el aumento del tamaño de las fibras musculares debido al entrenamiento y la alimentación adecuada. Existen dos tipos principales:\n"
            + "1. Hipertrofia miofibrilar: Aumento de las proteínas contráctiles dentro del músculo, lo que mejora la fuerza. \n"
            + "2. Hipertrofia sarcoplásmica: Aumento del volumen de sarcoplasma (líquido intracelular), lo que genera un mayor tamaño muscular sin tanta ganancia de fuerza. \n"
            + "Para lograr la hipertrofia, es clave:\n"
            +"-Entrenar con sobrecarga progresiva.\n"
            +"-Seguir una dieta rica en proteínas y calorías adecuadas.\n"
            +"-Descansar lo suficiente para permitir la recuperación muscular.", "HIPERTORFIA", JOptionPane.INFORMATION_MESSAGE);
            break;
            case "fuerza":
            JOptionPane.showMessageDialog(null, "FUERZA\n"
            +"La fuerza es la capacidad del músculo para generar tensión y vencer una resistencia. Existen distintos tipos de fuerza:\n"
            +"-Fuerza máxima: La mayor cantidad de peso que se puede levantar en una sola repetición.\n"
            +"-Fuerza explosiva: La capacidad de generar fuerza en el menor tiempo posible (como en el levantamiento olímpico).\n"
            +"-Fuerza resistencia: La capacidad de mantener una fuerza durante un período prolongado (como en el entrenamiento de resistencia).", "FUERZA", JOptionPane.INFORMATION_MESSAGE);
            break;
            case "comida":
            JOptionPane.showMessageDialog(null, "COMIDA\n"
            +"La alimentación es fundamental para el rendimiento y la recuperación muscular. Algunos puntos clave: \n"
            +"Proteínas: Necesarias para la reparación y crecimiento muscular (pollo, carne, huevos, pescado, legumbres).\n"
            +"Carbohidratos: Fuente principal de energía para entrenamientos intensos (arroz, avena, papa, frutas).\n"
            +"Grasas saludables: Importantes para la producción de hormonas y el funcionamiento celular (aguacate, frutos seco, aceite de oliva).\n"
            +"Hidratación: El agua y los electrolitos son esenciales para el rendimiento y la recuperación.", elegir, JOptionPane.INFORMATION_MESSAGE);
            break;
            default: JOptionPane.showMessageDialog(null, "ERROR: HAS ESCRITO MAS LAS OPCIONES","ERROR", JOptionPane.ERROR_MESSAGE);
                break;
        }
    }
}
