package proyectodeprogramacion;

public class Main {
    public static void main(String[] args) {

        CentroControl control = new CentroControl();

        Vehiculo d1 = new DronTransporte("D1");
        Vehiculo c1 = new CamionAutonomo("C1");

        control.registrarUnidad(d1);
        control.registrarUnidad(c1);

        control.monitorearFlota();
    }
}
