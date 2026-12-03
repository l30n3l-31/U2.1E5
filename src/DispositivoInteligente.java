public class DispositivoInteligente {
    private String nombre;
    private boolean conectado;
    private boolean encendido;
    private String configuracionActual;

    public DispositivoInteligente(String nombre, boolean conectado) {
        this.nombre = nombre;
        this.conectado = conectado;
        this.encendido = false;
        this.configuracionActual = "Por defecto";
    }

    public String getNombre() {
        return nombre;
    }

    public boolean isConectado() {
        return conectado;
    }

    public void encender() {
        if (!conectado) {
            System.out.println("[HubCentral] " + nombre + " está desconectado. No se envía ENCENDER.");
            return;
        }
        encendido = true;
        System.out.println("[HubCentral] " + nombre + " encendido.");
    }

    public void apagar() {
        if (!conectado) {
            System.out.println("[HubCentral] " + nombre + " está desconectado. No se envía APAGAR.");
            return;
        }
        encendido = false;
        System.out.println("[HubCentral] " + nombre + " apagado.");
    }

    public void configurar(String parametro) {
        if (!conectado) {
            System.out.println("[HubCentral] " + nombre + " está desconectado. No se envía CONFIGURAR (" + parametro + ").");
            return;
        }
        this.configuracionActual = parametro;
        System.out.println("[HubCentral] " + nombre + " configurado en: " + parametro);
    }

    @Override
    public String toString() {
        return nombre + " [Conectado=" + conectado + ", Encendido=" + encendido + ", Config=" + configuracionActual + "]";
    }
}