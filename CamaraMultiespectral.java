/**
 * CamaraMultiespectral
 * Dispositivo óptico que mide bandas espectrales. Implementa Medible y Registrable.
 */
public class CamaraMultiespectral extends Dispositivo implements Medible, Registrable {
    private String rangoEspectral; // ej. "NIR, RedEdge"
    private String resolucion;     // ej. "12MP"

    public CamaraMultiespectral(int id, String nombre, String fabricante, double consumoW,
                                String rangoEspectral, String resolucion) {
        super(id, nombre, fabricante, consumoW);
        this.rangoEspectral = rangoEspectral;
        this.resolucion = resolucion;
    }

    @Override
    public String medir() {
        // Simulación simple
        double ndvi = 0.2 + Math.random() * 0.6; // 0.2–0.8
        return "NDVI aprox: " + String.format("%.2f", ndvi) + " (" + rangoEspectral + ", " + resolucion + ")";
    }

    @Override
    public void registrarEvento(String evento) {
        // Sin impresión.
    }

    @Override
    public String toString() {
        return "CamaraMultiespectral{" + super.toString() + ", rango=" + rangoEspectral + ", res=" + resolucion + "}";
    }
}

