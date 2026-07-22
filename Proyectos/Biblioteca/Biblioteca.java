
import java.time.LocalDate;
import java.util.ArrayList;

class Biblioteca {
    ArrayList<Usuario> usuarios = new ArrayList<>();
    ArrayList<MaterialBiblioteca> materiales = new ArrayList<>();
    ArrayList<Prestamo> prestamos = new ArrayList<>();

    public void registrarUsuario(String nombre, String id, String tipo) {
        Usuario nuevo = new Usuario(nombre, id, tipo);
        usuarios.add(nuevo);
        System.out.println("Usuario registrado: " + nuevo);
    }

    public void agregarMaterial(MaterialBiblioteca material) {
        materiales.add(material);
        System.out.println("Material agregado: " + material);
    }

    public void prestarMaterial(String idUsuario, int codigoMaterial) {
        Usuario usuario = buscarUsuarioPorId(idUsuario);
        if (usuario == null) {
            System.out.println("Usuario no encontrado.");
            return;
        }

        if (!usuario.puedePrestar()) {
            System.out.println("El usuario ya tiene 3 materiales prestados.");
            return;
        }

        MaterialBiblioteca material = buscarMaterialPorCodigo(codigoMaterial);
        if (material == null) {
            System.out.println("Material no encontrado.");
            return;
        }

        if (estaPrestado(material)) {
            System.out.println("El material ya está prestado.");
            return;
        }

        LocalDate fechaInicio = LocalDate.now();
        LocalDate fechaFin = fechaInicio.plusWeeks(1);
        Prestamo prestamo = new Prestamo(usuario, material, fechaInicio, fechaFin);

        prestamos.add(prestamo);
        usuario.agregarPrestamo(prestamo);

        System.out.println("Préstamo exitoso: " + prestamo);
    }

    public void devolverMaterial(String idUsuario, int codigoMaterial) {
        Prestamo prestamoEncontrado = null;

        for (Prestamo p : prestamos) {
            if (p.getUsuario().getId().equals(idUsuario) && p.getMaterial().getCodigo() == codigoMaterial) {
                prestamoEncontrado = p;
                break;
            }
        }

        if (prestamoEncontrado == null) {
            System.out.println("Préstamo no encontrado.");
            return;
        }

        prestamos.remove(prestamoEncontrado);
        prestamoEncontrado.getUsuario().eliminarPrestamo(prestamoEncontrado);
        System.out.println("Material devuelto: " + prestamoEncontrado.getMaterial().getTitulo());
    }

    public Usuario buscarUsuarioPorId(String id) {
        for (Usuario u : usuarios) {
            if (u.getId().equals(id)) return u;
        }
        return null;
    }

    public MaterialBiblioteca buscarMaterialPorCodigo(int codigo) {
        for (MaterialBiblioteca m : materiales) {
            if (m.getCodigo() == codigo) return m;
        }
        return null;
    }

    public boolean estaPrestado(MaterialBiblioteca material) {
        for (Prestamo p : prestamos) {
            if (p.getMaterial().getCodigo() == material.getCodigo()) {
                return true;
            }
        }
        return false;
    }

    public void mostrarEstado() {
        System.out.println("\n--- ESTADO ACTUAL ---");

        System.out.println("\nUsuarios:");
        for (Usuario u : usuarios) {
            System.out.println(u);
            for (Prestamo p : u.getPrestamos()) {
                System.out.println("  - " + p);
            }
        }

        System.out.println("\nMateriales disponibles:");
        for (MaterialBiblioteca m : materiales) {
            if (!estaPrestado(m)) {
                System.out.println(m);
            }
        }

        System.out.println("\nPréstamos activos:");
        for (Prestamo p : prestamos) {
            System.out.println(p);
        }
    }

    public void verificarRecordatorios() {
        System.out.println("\n--- RECORDATORIOS DE DEVOLUCIÓN ---");
        for (Prestamo p : prestamos) {
            p.mostrarRecordatorio();
        }
    } 
}
