/**
 * SensorSuelo
 * Mide humedad/temperatura del suelo. Implementa Medible y Registrable.
 */
public class SensorSuelo extends Dispositivo implements Medible, Registrable {
    private String tipoSensor;     // "humedad" o "temperatura"
    private double ultimaMedicion; // cache local

    public SensorSuelo(int id, String nombre, String fabricante, double consumoW, String tipoSensor) {
        super(id, nombre, fabricante, consumoW);
        this.tipoSensor = tipoSensor;
        this.ultimaMedicion = 0.0;
    }

    public String getTipoSensor() { return tipoSensor; }

    @Override
    public String medir() {
        // Simulación simple: generar una lectura dummy
        if ("humedad".equalsIgnoreCase(tipoSensor)) {
            ultimaMedicion = 35 + Math.random() * 25; // 35–60 %
            return "Humedad del suelo: " + String.format("%.1f%%", ultimaMedicion);
        } else {
            ultimaMedicion = 18 + Math.random() * 10; // 18–28 °C
            return "Temperatura del suelo: " + String.format("%.1f°C", ultimaMedicion);
        }
    }

    @Override
    public void registrarEvento(String evento) {
        // No imprime. El controlador podría guardar estos eventos si mantiene un log.
        // Aquí podrías almacenar en una lista interna si quisieras.
    }

    @Override
    public String toString() {
        return "SensorSuelo{" + super.toString() + ", tipo=" + tipoSensor + "}";
    }
}

