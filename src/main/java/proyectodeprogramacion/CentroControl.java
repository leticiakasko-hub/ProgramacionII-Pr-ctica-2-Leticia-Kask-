package proyectodeprogramacion;
import java.util.ArrayList;
import java.util.stream.Collectors;

public class CentroControl {

    private ArrayList<Vehiculo> flota;

    public CentroControl() {
        flota = new ArrayList<>();
    }

    public void crearVehiculo(Vehiculo v) {
        flota.add(v);
    }

    public void listarVehiculos() {

        flota.forEach(v ->
            System.out.println("ID: " + v.getId()
            + " | Tipo: "
            + v.getClass().getSimpleName())
        );
    }

    public Vehiculo buscarVehiculo(String id) {

        for (Vehiculo v : flota) {

            if (v.getId().equals(id)) {
                return v;
            }
        }

        return null;
    }

    public void modificarVehiculo(String idViejo, String nuevoId) {

        Vehiculo v = buscarVehiculo(idViejo);

        if (v != null) {
            v.setId(nuevoId);
            System.out.println("Vehiculo modificado.");
        } else {
            System.out.println("Vehiculo no encontrado.");
        }
    }

    public void eliminarVehiculo(String id) {

        flota.removeIf(v ->
            v.getId().equals(id)
        );

        System.out.println("Vehiculo eliminado.");
    }

    public void mostrarConectables() {

        flota.stream()
                .filter(v -> v instanceof IConectable)
                .forEach(v ->
                    System.out.println(v.getId())
                );
    }

    public void mostrarIds() {

        flota.stream()
                .map(v -> v.getId())
                .forEach(System.out::println);
    }

    public long contarVehiculos() {

        return flota.stream().count();
    }

    public void buscarPorTipo(Class tipo) {

        flota.stream()
                .filter(v ->
                    v.getClass().equals(tipo)
                )
                .forEach(v ->
                    System.out.println(v.getId())
                );
    }

    public void ordenarPorId() {

        flota.stream()
                .sorted((v1, v2) ->
                    v1.getId().compareTo(v2.getId())
                )
                .forEach(v ->
                    System.out.println(v.getId())
                );
    }

    public void ordenarPorTipo() {

        flota.stream()
                .sorted((v1, v2) ->
                    v1.getClass().getSimpleName()
                    .compareTo(v2.getClass().getSimpleName())
                )
                .forEach(v ->
                    System.out.println(
                        v.getClass().getSimpleName()
                    )
                );
    }

}