
public class Articulo extends MaterialBiblioteca {
    public Articulo(String titulo, int codigo) {
        super(titulo, codigo); 
    }

    @Override
    public String getTipo() {
        return "Artículo";
    }
}
