/**
 * ValvulaInteligente
 * Controla flujo de agua. Implementa Accionable.
 */
public class ValvulaInteligente extends Dispositivo implements Accionable {
    private boolean estado; // true=abierta, false=cerrada

    public ValvulaInteligente(int id, String nombre, String fabricante, double consumoW) {
        super(id, nombre, fabricante, consumoW);
        this.estado = false;
    }

    @Override
    public String ejecutarAccion() {
        estado = !estado;
        return "Válvula " + (estado ? "ABIERTA" : "CERRADA");
    }

    @Override
    public String toString() {
        return "ValvulaInteligente{" + super.toString() + ", estado=" + (estado ? "abierta" : "cerrada") + "}";
    }
}

