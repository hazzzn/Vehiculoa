public class TestVehiculo {
    public static void main(String[] args) {
        Coche coche = new Coche("Seat", "Ibiza", 2021, 5);
        Moto moto = new Moto("Yamaha", "MT-07", 2023, 689);

        System.out.println("--- COCHE (" + coche.descripcionCorta() + ") ---");
        coche.mostrarInformacion();

        System.out.println("\n--- MOTO (" + moto.descripcionCorta() + ") ---");
        moto.mostrarInformacion();
    }
}
