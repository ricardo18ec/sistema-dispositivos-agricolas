/**
 * Registrable
 * Contrato para dispositivos que registran eventos/acciones.
 */
public interface Registrable {
    /** Registra un evento (el controlador decide si lo guarda o lo muestra). */
    void registrarEvento(String evento);
}

