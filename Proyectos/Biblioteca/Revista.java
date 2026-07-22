
public class Revista extends MaterialBiblioteca {
    public Revista(String titulo, int codigo) {
        super(titulo, codigo); 
    }

    @Override
    public String getTipo() {
        return "Revista";
    }
}
