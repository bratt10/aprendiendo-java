
class Libro extends MaterialBiblioteca {
    private String titulo;
    private String autor;
    private int codigo;
    private boolean prestado;
    
    public Libro(String titulo, String autor, int codigo, boolean prestado){
        super(titulo, codigo);
        this.autor=autor;
        this.prestado=false;
    }
    public String getTitulo(){
        return titulo;
    }
    public String getAutor(){
        return autor;
    }
    public int getCodigo(){
        return codigo;
    }
    public boolean getPrestado(){
        return prestado;
    }
    public void setTitulo(String titulo) {
    this.titulo = titulo;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public void setPrestado(boolean prestado) {
        this.prestado=prestado;
    }
    public String getTipo(){
        return "Libro";
    }
    @Override
    public String toString() {
        return "Libro: titulo= " + titulo + ", autor= " + autor + ", codigo= " + codigo + ", prestado=" + prestado ;
    }
    
}