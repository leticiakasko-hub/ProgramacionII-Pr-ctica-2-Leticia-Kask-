package proyectodeprogramacion;

public class CamionAutonomo extends Vehiculo {

    public CamionAutonomo(String id) {
        super(id);
    }

    @Override
    public void patronMovimiento() {
        System.out.println("El camión se mueve por carretera.");
    }
}