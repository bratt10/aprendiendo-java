
public class Pelicula extends MaterialBiblioteca {
    private String director;
    private int duracionMinutos;
    private String genero;

    public Pelicula(String titulo, int codigo, String director, int duracionMinutos, String genero) {
        super(titulo, codigo); 
        this.director = director;
        this.duracionMinutos = duracionMinutos;
        this.genero = genero;
    }

    @Override
    public String getTipo() {
        return "Película";
    }

    @Override
    public String toString() {
        return super.toString() + ", Director: " + director + ", Duración: " + duracionMinutos + " min, Género: " + genero;
    }
}
