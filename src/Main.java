import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n=== SISTEMA DE CONTROL DE MANTENIMIENTO ===");
            System.out.println("1. Registrar equipo");
            System.out.println("2. Registrar mantenimiento");
            System.out.println("3. Salir");
            System.out.print("Selecciona una opción: ");

            opcion = sc.nextInt();
            sc.nextLine(); // limpiar buffer

            switch (opcion) {
                case 1:
                    System.out.print("ID del equipo: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Nombre del equipo: ");
                    String nombre = sc.nextLine();

                    System.out.print("Tipo de equipo: ");
                    String tipo = sc.nextLine();

                    Equipo equipo = new Equipo(id, nombre, tipo);
                    GestorArchivo.guardar("data/equipos.txt", equipo.toArchivo());

                    System.out.println("Equipo registrado correctamente");
                    break;

                case 2:
                    System.out.print("ID del equipo: ");
                    int idEquipo = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Fecha (dd/mm/aaaa): ");
                    String fecha = sc.nextLine();

                    System.out.print("Descripción del mantenimiento: ");
                    String descripcion = sc.nextLine();

                    Mantenimiento mantenimiento = new Mantenimiento(idEquipo, fecha, descripcion);
                    GestorArchivo.guardar("data/mantenimientos.txt", mantenimiento.toArchivo());

                    System.out.println("Mantenimiento registrado correctamente");
                    break;

                case 3:
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opción no válida");
            }

        } while (opcion != 3);

        sc.close();
    }
}
