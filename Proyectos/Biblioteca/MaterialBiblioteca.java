
public abstract class MaterialBiblioteca {
    protected String titulo;
    protected int codigo;

    public MaterialBiblioteca(String titulo, int codigo) {
        this.titulo = titulo;
        this.codigo = codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public int getCodigo() {
        return codigo;
    }

    public abstract String getTipo();

    @Override
    public String toString() {
        return "Tipo: " + getTipo() + ", Título: '" + titulo + "', Código: " + codigo;
    }
}
