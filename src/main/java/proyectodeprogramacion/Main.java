package proyectodeprogramacion;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        CentroControl control = new CentroControl();

        int opcion;

        do {

            System.out.println("\n===== MENU =====");

            System.out.println("1. Crear vehiculo");
            System.out.println("2. Listar vehiculos");
            System.out.println("3. Buscar vehiculo");
            System.out.println("4. Modificar vehiculo");
            System.out.println("5. Eliminar vehiculo");
            System.out.println("6. Mostrar conectables");
            System.out.println("7. Mostrar IDs");
            System.out.println("8. Contar vehiculos");
            System.out.println("9. Buscar por tipo");
            System.out.println("10. Ordenar por ID");
            System.out.println("11. Ordenar por tipo");
            System.out.println("0. Salir");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:

                    System.out.println("\n1. Dron");
                    System.out.println("2. Camion");

                    int tipo = sc.nextInt();
                    sc.nextLine();

                    System.out.println("Ingrese ID:");

                    String id = sc.nextLine();

                    if (tipo == 1) {

                        control.crearVehiculo( new DronTransporte(id));

                    } else {

                        control.crearVehiculo( new CamionAutonomo(id));
                    }

                    System.out.println("Vehiculo creado.");

                    break;

                case 2:

                    System.out.println("\nLISTA DE VEHICULOS");

                    control.listarVehiculos();

                    break;

                case 3:

                    System.out.println("Ingrese ID:");

                    id = sc.nextLine();

                    Vehiculo v = control.buscarVehiculo(id);

                    if (v != null) {

                        System.out.println( "Encontrado: "  + v.getId());

                    } else {

                        System.out.println("Vehiculo no encontrado");
                    }

                    break;

                case 4:

                    System.out.println("Ingrese ID viejo:");

                    String viejo = sc.nextLine();

                    System.out.println("Ingrese nuevo ID:");

                    String nuevo = sc.nextLine();

                    control.modificarVehiculo( viejo, nuevo);

                    break;

                case 5:

                    System.out.println("Ingrese ID:");

                    id = sc.nextLine();

                    control.eliminarVehiculo(id);

                    break;

                case 6:

                    System.out.println("\nVEHICULOS CONECTABLES");

                    control.mostrarConectables();

                    break;

                case 7:

                    System.out.println("\nLISTA DE IDS");

                    control.mostrarIds();

                    break;

                case 8:

                    System.out.println("\nCANTIDAD DE VEHICULOS");

                    System.out.println( control.contarVehiculos());

                    break;

                case 9:

                    System.out.println("\n1. Dron");
                    System.out.println("2. Camion");

                    tipo = sc.nextInt();
                    sc.nextLine();

                    if (tipo == 1) {

                        control.buscarPorTipo( DronTransporte.class);

                    } else {

                        control.buscarPorTipo(CamionAutonomo.class);
                    }

                    break;

                case 10:

                    System.out.println("\nORDENADOS POR ID");

                    control.ordenarPorId();

                    break;

                case 11:

                    System.out.println("\nORDENADOS POR TIPO");

                    control.ordenarPorTipo();

                    break;

                case 0:

                    System.out.println("Saliendo...");

                    break;

                default:

                    System.out.println(
                            "Opcion invalida");
            }

        } while (opcion != 0);

    }

}