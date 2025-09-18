import java.util.ArrayList;

public class Agenda {
    private ArrayList<Contacto> contactos;

    public Agenda() {
        contactos = new ArrayList<>();
    }

    public void añadirContacto(String nombre, String telefono) {
        contactos.add(new Contacto(nombre, telefono));
        System.out.println("Contacto añadido correctamente.");
    }

    public void mostrarContactos() {
        if (contactos.isEmpty()) {
            System.out.println("No hay contactos guardados.");
        } else {
            for (Contacto c : contactos) {
                System.out.println(c);
            }
        }


    }

    public void buscarPorNombre(String nombre) {
        for (Contacto c : contactos) {
            if (c.getNombre().equalsIgnoreCase(nombre)) {
                System.out.println("Teléfono de " + nombre + ": " + c.getTelefono());
                return;
            }
        }
        System.out.println("No se encontró ningún contacto con el nombre: " + nombre);
}
}