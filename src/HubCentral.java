import java.util.ArrayList;
import java.util.List;

public class HubCentral {
    private List<DispositivoInteligente> dispositivos;

    public HubCentral() {
        this.dispositivos = new ArrayList<>();
    }

    public void agregarDispositivo(DispositivoInteligente dispositivo) {
        if (dispositivo != null) {
            dispositivos.add(dispositivo);
        }
    }

    public void activarModoNoche() {
        System.out.println("=== Activando Modo Noche ===");
        for (DispositivoInteligente d : dispositivos) {
            if (!d.isConectado()) {
                System.out.println("Omitido (sin conexión): " + d.getNombre());
                continue;
            }
            if (d.getNombre().toLowerCase().contains("aire") || d.getNombre().toLowerCase().contains("termostato")) {
                d.encender();
                d.configurar("22°C - Modo Silencioso");
            } else {
                d.configurar("Luz tenue 10%");
                d.apagar();
            }
        }
        System.out.println("=== Reporte Final Modo Noche ===");
        for (DispositivoInteligente d : dispositivos) {
            System.out.println("- " + d);
        }
    }
}