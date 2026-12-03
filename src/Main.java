public class Main {
    public static void main(String[] args) {
        HubCentral hub = new HubCentral();
        hub.agregarDispositivo(new DispositivoInteligente("Foco Living", true));
        hub.agregarDispositivo(new DispositivoInteligente("Aire Dormitorio", true));
        hub.agregarDispositivo(new DispositivoInteligente("Persiana Patio", false));

        hub.activarModoNoche();
    }
}
