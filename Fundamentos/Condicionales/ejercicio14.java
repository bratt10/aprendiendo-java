import javax.swing.JOptionPane;
public class ejercicio14 {
    public static void main(String[] args) {
        String unidad;
        float kg, g, mg, micro, tone;
        unidad =JOptionPane.showInputDialog("Ingrese la unidad en la que desea convetir\n"

        + "Gramos\n"
        +"Miligramos\n"
        + "Microgramo\n"
        + "Tonelada");
        kg = Float.parseFloat(JOptionPane.showInputDialog("INGRESE LA CANTIDAD DE KILOGRAMOS QUE VA A CONVERTIR"));
        unidad=unidad.toUpperCase();
        switch (unidad) {
            case "GRAMOS":
            g = kg * 1000;
            JOptionPane.showMessageDialog(null, ("LOS GRAMOS DE LA CANTIDAD DE "+kg +"KG A GRAMOS ES DE "+g+" GRAMOS"));
            break;
            case "MILIGRAMOS":
            mg = kg * 1_000_000;
            JOptionPane.showMessageDialog(null,("LOS GRAMOS DE LA CANTIDAD DE "+kg +"KG A MILIGRAMOS ES DE "+mg+" MILIGRAMOS"));
            break;    
            case "MICROGRAMO":
            micro = kg * 1_000_000_000;
            JOptionPane.showMessageDialog(null, ("LOS GRAMOS DE LA CANTIDAD DE "+kg +"KG A MICROGRAMO ES DE "+micro+" MICROGRAMO"));
            break;
            case "TONELADA":
            tone = kg * 0.001f;
            JOptionPane.showMessageDialog(null, ("LOS GRAMOS DE LA CANTIDAD DE "+kg +"KG A TONELADA ES DE "+tone+" TONELADAS"));
            break;
            default:     JOptionPane.showMessageDialog(null, "Unidad no válida. Intente nuevamente.");
                break;
        }
    }
     }

