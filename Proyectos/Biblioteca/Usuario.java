
import java.util.ArrayList;

public class Usuario {
    private String nombre;
    private String id;
    private String tipo; 
    private ArrayList<Prestamo> prestamos = new ArrayList<>();

    public Usuario(String nombre, String id, String tipo) {
        this.nombre = nombre;
        this.id = id;
        this.tipo = tipo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getId() {
        return id;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public ArrayList<Prestamo> getPrestamos() {
        return prestamos;
    }

    public boolean puedePrestar() {
        return prestamos.size() < 3;
    }

    public void agregarPrestamo(Prestamo prestamo) {
        this.prestamos.add(prestamo);
    }

    public void eliminarPrestamo(Prestamo prestamo) {
        this.prestamos.remove(prestamo);
    }

    public void mostrarRecordatorio() {
        for (Prestamo p : prestamos) {
            p.mostrarRecordatorio();
        }
    }

    @Override
    public String toString() {
        return "Usuario nombre=" + nombre + ", id=" + id + ", tipo=" + tipo + ", préstamos activos=" + prestamos.size();
    }
}
