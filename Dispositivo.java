/**
 * Dispositivo
 * Clase base abstracta para todos los equipos del sistema.
 * Implementa Comparable por consumo eléctrico (ascendente).
 *
 * Regla: no imprime en consola (solo Main imprime).
 */
public abstract class Dispositivo implements Comparable<Dispositivo> {
    private int id;
    private String nombre;
    private String fabricante;
    private double consumoElectrico; // en W

    public Dispositivo(int id, String nombre, String fabricante, double consumoElectrico) {
        this.id = id;
        this.nombre = nombre;
        this.fabricante = fabricante;
        this.consumoElectrico = consumoElectrico;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getFabricante() { return fabricante; }
    public double getConsumoElectrico() { return consumoElectrico; }
    public void setConsumoElectrico(double consumoElectrico) { this.consumoElectrico = consumoElectrico; }

    /** Comparación por consumo eléctrico (asc) */
    @Override
    public int compareTo(Dispositivo o) {
        return Double.compare(this.consumoElectrico, o.consumoElectrico);
    }

    /** Descripción legible para usar en Main */
    @Override
    public String toString() {
        return "ID=" + id + ", " + nombre + " (" + fabricante + "), consumo=" + String.format("%.2fW", consumoElectrico);
    }

    /** equals por ID (útil para búsquedas) */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Dispositivo)) return false;
        return this.id == ((Dispositivo) obj).id;
    }

    @Override
    public int hashCode() { return Integer.hashCode(id); }
}

