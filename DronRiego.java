/**
 * DronRiego
 * Ejecuta riego en área determinada. Implementa Accionable y Registrable.
 */
public class DronRiego extends Dispositivo implements Accionable, Registrable {
    private double capacidadTanqueL; // litros
    private double areaCoberturaHa;  // hectáreas
    private double nivelBateria;     // 0–100%

    public DronRiego(int id, String nombre, String fabricante, double consumoW,
                     double capacidadTanqueL, double areaCoberturaHa) {
        super(id, nombre, fabricante, consumoW);
        this.capacidadTanqueL = capacidadTanqueL;
        this.areaCoberturaHa = areaCoberturaHa;
        this.nivelBateria = 100.0;
    }

    @Override
    public String ejecutarAccion() {
        // Simula uso de batería y consumo de tanque
        double aguaUsada = Math.min(capacidadTanqueL, 5 + Math.random() * 10);
        nivelBateria = Math.max(0, nivelBateria - (5 + Math.random() * 8));
        return "Riego ejecutado en ~" + String.format("%.2f", (aguaUsada / capacidadTanqueL) * areaCoberturaHa)
                + " ha. Batería: " + String.format("%.0f%%", nivelBateria);
    }

    @Override
    public void registrarEvento(String evento) {
        // Sin impresión. Podría enviarse a un log de Controlador.
    }

    @Override
    public String toString() {
        return "DronRiego{" + super.toString() + ", tanque=" + capacidadTanqueL + "L, área=" + areaCoberturaHa + "ha}";
    }
}
