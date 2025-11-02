/**
 * EstacionMeteorologica
 * Mide variables ambientales (temperatura, humedad, viento).
 */
public class EstacionMeteorologica extends Dispositivo implements Medible, Registrable {
    private double temperatura;
    private double humedad;
    private double velocidadViento;

    public EstacionMeteorologica(int id, String nombre, String fabricante, double consumoW) {
        super(id, nombre, fabricante, consumoW);
        this.temperatura = 0;
        this.humedad = 0;
        this.velocidadViento = 0;
    }

    @Override
    public String medir() {
        // Simula mediciones
        temperatura = 18 + Math.random() * 12;    // 18–30 °C
        humedad = 40 + Math.random() * 40;        // 40–80 %
        velocidadViento = Math.random() * 25;     // 0–25 km/h
        return "Clima: " + String.format("%.1f°C, %.0f%% HR, %.1f km/h", temperatura, humedad, velocidadViento);
    }

    @Override
    public void registrarEvento(String evento) {
        // Sin impresión. El Main decide mostrar registros si Controlador los expone.
    }

    @Override
    public String toString() {
        return "EstacionMeteorologica{" + super.toString() + "}";
    }
}

