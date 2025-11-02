import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * ControladorCooperativa
 * Administra un catálogo polimórfico de Dispositivo.
 * No imprime; expone datos para que Main los muestre.
 */
public class ControladorCooperativa {
    private final List<Dispositivo> catalogo;

    public ControladorCooperativa() {
        this.catalogo = new ArrayList<>();
    }

    /** Carga inicial de ejemplo (mín. 10 dispositivos) */
    public void inicializarCatalogo() {
        catalogo.clear();
        catalogo.add(new SensorSuelo(1, "Sensor H1", "AgriTech", 1.5, "humedad"));
        catalogo.add(new SensorSuelo(2, "Sensor T1", "AgriTech", 1.6, "temperatura"));
        catalogo.add(new EstacionMeteorologica(3, "Meteo A", "MeteoCorp", 12.0));
        catalogo.add(new DronRiego(4, "Dron R-10", "SkyFarm", 80.0, 15.0, 2.5));
        catalogo.add(new DronMonitoreo(5, "Dron M-4K", "SkyFarm", 65.0, "4K", 40));
        catalogo.add(new CamaraMultiespectral(6, "Cam MS-12", "OptiSense", 9.5, "NIR/RedEdge", "12MP"));
        catalogo.add(new ValvulaInteligente(7, "Válvula Norte", "HydroIQ", 2.0));
        catalogo.add(new DronRiego(8, "Dron R-7", "AgroFly", 75.0, 10.0, 1.8));
        catalogo.add(new DronMonitoreo(9, "Dron M-1080", "AgroFly", 58.0, "1080p", 50));
        catalogo.add(new EstacionMeteorologica(10, "Meteo B", "MeteoCorp", 13.5));
    }

    public List<String> listarEquipos() {
        List<String> out = new ArrayList<>();
        for (Dispositivo d : catalogo) out.add(d.toString());
        return out;
    }

    public Dispositivo buscarPorId(int id) {
        for (Dispositivo d : catalogo) if (d.getId() == id) return d;
        return null;
    }

    public Dispositivo buscarPorNombre(String nombre) {
        for (Dispositivo d : catalogo) if (d.getNombre().equalsIgnoreCase(nombre)) return d;
        return null;
    }

    public List<String> ordenarPorConsumo() {
        List<Dispositivo> copia = new ArrayList<>(catalogo);
        Collections.sort(copia);
        List<String> out = new ArrayList<>();
        for (Dispositivo d : copia) out.add(d.toString());
        return out;
    }

    /** Ejecuta acción si el dispositivo es Accionable */
    public String ejecutarAccion(int id) {
        Dispositivo d = buscarPorId(id);
        if (d == null) return "No existe dispositivo con ID " + id;
        if (d instanceof Accionable) return ((Accionable) d).ejecutarAccion();
        return "El dispositivo con ID " + id + " no es Accionable.";
    }

    /** Mide si el dispositivo es Medible */
    public String medir(int id) {
        Dispositivo d = buscarPorId(id);
        if (d == null) return "No existe dispositivo con ID " + id;
        if (d instanceof Medible) return ((Medible) d).medir();
        return "El dispositivo con ID " + id + " no es Medible.";
    }

    /** Registra evento si es Registrable */
    public String registrarEvento(int id, String evento) {
        Dispositivo d = buscarPorId(id);
        if (d == null) return "No existe dispositivo con ID " + id;
        if (d instanceof Registrable) {
            ((Registrable) d).registrarEvento(evento);
            return "Evento registrado en dispositivo " + id + ".";
        }
        return "El dispositivo con ID " + id + " no es Registrable.";
    }
}
