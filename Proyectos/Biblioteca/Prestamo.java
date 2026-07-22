
import java.time.LocalDate;

public class Prestamo {
    private Usuario usuario;
    private MaterialBiblioteca material;
    private LocalDate fechaPrestamo;
    private LocalDate fechaDevolucion;

    public Prestamo(Usuario usuario, MaterialBiblioteca material, LocalDate fechaPrestamo, LocalDate fechaDevolucion) {
        this.usuario = usuario;
        this.material = material;
        this.fechaPrestamo = fechaPrestamo;
        this.fechaDevolucion = fechaDevolucion;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public MaterialBiblioteca getMaterial() {
        return material;
    }

    public LocalDate getFechaPrestamo() {
        return fechaPrestamo;
    }

    public LocalDate getFechaDevolucion() {
        return fechaDevolucion;
    }
    public void setFechaDevolucion(LocalDate fechaDevolucion) { 
        this.fechaDevolucion = fechaDevolucion;
    }
    public void mostrarRecordatorio(){
        LocalDate fechaActual = LocalDate.now();

        if (this.fechaDevolucion.isEqual(fechaActual) || this.fechaDevolucion.isBefore(fechaActual)) {
            System.out.println("Recordatorio el libro "+this.material.getTitulo()+" debe ser devuelto");
        }
    }

    @Override
    public String toString() {
        return material.getTipo() + " '" + material.getTitulo() + "' prestado a " + usuario.getNombre()+ " desde " + fechaPrestamo + " hasta " + fechaDevolucion;
    }
}