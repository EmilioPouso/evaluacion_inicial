import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Agenda agenda = new Agenda();
        int opcion;

        do {
            System.out.println("\n AGENDA DE CONTACTOS ");
            System.out.println(" =================== ");
            System.out.println("1. Añadir contacto");
            System.out.println("2. Mostrar todos los contactos");
            System.out.println("3. Buscar contacto ");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("Introduzca el nombre: ");
                    String nombre = sc.nextLine();
                    System.out.print("Introduzca el teléfono: ");
                    String telefono = sc.nextLine();
                    agenda.añadirContacto(nombre, telefono);
                    break;
                case 2:
                    agenda.mostrarContactos();
                    break;
                case 3:
                    System.out.print("Introduzca el nombre a buscar: ");
                    String buscar = sc.nextLine();
                    agenda.buscarPorNombre(buscar);
                    break;
                case 4:
                    System.out.println("Saliendo de la aplicación...");
                    break;
                default:
                    System.out.println("Opción no válida. Intenta de nuevo.");
            }
        } while (opcion != 4);

        sc.close();
}
}