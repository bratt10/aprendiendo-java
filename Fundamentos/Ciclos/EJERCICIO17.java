import javax.swing.JOptionPane;

public class EJERCICIO17 {
    public static void main(String[] args) {
        int codigo, litro, contador = 0, litrosArticulo1 = 0, facturasMayores600 = 0;
        float facturaTotal = 0, precioPorLitro = 0;
        final float TASA_CAMBIO_EURO_DOLAR = 1.1f; // Suponiendo 1€ = 1.1$
        
        for (int i = 1; i <= 5; i++) {
            contador++;
            codigo = Integer.parseInt(JOptionPane.showInputDialog("Artículo " + contador + "\nIngrese el código del artículo (1, 2 o 3): "));
            litro = Integer.parseInt(JOptionPane.showInputDialog("Artículo " + contador + "\nIngrese la cantidad vendida en litros: "));
            
            // Asignar precio según el código del artículo
            switch (codigo) {
                case 1:
                    precioPorLitro = 0.6f;
                    break;
                case 2:
                    precioPorLitro = 3.0f;
                    break;
                case 3:
                    precioPorLitro = 1.25f * TASA_CAMBIO_EURO_DOLAR; // Convertir a dólares
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Código inválido, intente de nuevo.");
                    i--; // Repetir la iteración si el código es incorrecto
                    continue;
            }
            
            float factura = litro * precioPorLitro;
            facturaTotal += factura;
            
            if (codigo == 1) {
                litrosArticulo1 += litro;
            }
            
            if (factura > 600) {
                facturasMayores600++;
            }
        }
        
        JOptionPane.showMessageDialog(null, "FACTURACIÓN TOTAL: $" + facturaTotal +
                                      "\nTOTAL DE LITROS VENDIDOS DEL ARTÍCULO 1: " + litrosArticulo1 +
                                      "\nNÚMERO DE FACTURAS CON UN VALOR MAYOR A $600: " + facturasMayores600);
    }
}

    

