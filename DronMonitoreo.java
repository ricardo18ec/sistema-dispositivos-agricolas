/**
 * DronMonitoreo
 * Dron para captura de imágenes/monitoreo. Implementa Accionable y Registrable.
 */
public class DronMonitoreo extends Dispositivo implements Accionable, Registrable {
    private String resolucionCamara; // ej. "4K", "1080p"
    private double autonomiaVueloMin; // minutos
    private double bateria; // 0–100%

    public DronMonitoreo(int id, String nombre, String fabricante, double consumoW,
                         String resolucionCamara, double autonomiaVueloMin) {
        super(id, nombre, fabricante, consumoW);
        this.resolucionCamara = resolucionCamara;
        this.autonomiaVueloMin = autonomiaVueloMin;
        this.bateria = 100.0;
    }

    @Override
    public String ejecutarAccion() {
        bateria = Math.max(0, bateria - (8 + Math.random() * 10));
        return "Monitoreo aéreo realizado (" + resolucionCamara + "). Batería: " + String.format("%.0f%%", bateria);
    }

    @Override
    public void registrarEvento(String evento) {
        // Sin impresión.
    }

    @Override
    public String toString() {
        return "DronMonitoreo{" + super.toString() + ", cam=" + resolucionCamara + ", autonomía=" + autonomiaVueloMin + "min}";
    }
}
