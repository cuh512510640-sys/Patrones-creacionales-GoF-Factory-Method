package soporte.creador;

import soporte.producto.SolicitudSoporte;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * CREADOR ABSTRACTO (rol del patrón Factory Method).
 *
 * Declara el método de fábrica {@link #crearSolicitud(String, String, String)},
 * que cada subclase sobrescribe para decidir QUÉ producto concreto crear.
 *
 * Además contiene la lógica común del caso de uso "Registrar solicitud de soporte"
 * ({@link #registrarSolicitud(String, String)}), que usa el producto solo a través
 * de la interfaz {@link SolicitudSoporte}.
 */
public abstract class CreadorSolicitud {

    private int consecutivo = 0;
    private final List<SolicitudSoporte> historial = new ArrayList<>();

    /**
     * MÉTODO DE FÁBRICA. Las subclases deciden la clase concreta del producto.
     *
     * @param folio       folio ya generado
     * @param descripcion problema reportado
     * @param equipo      equipo o laboratorio afectado
     * @return una solicitud que cumple el contrato {@link SolicitudSoporte}
     */
    protected abstract SolicitudSoporte crearSolicitud(String folio, String descripcion, String equipo);

    /** Prefijo del folio para esta variante (HW, SW, RED...). */
    protected abstract String obtenerPrefijoFolio();

    /**
     * Operación del caso de uso. No sabe qué producto concreto se crea:
     * genera el folio, llama al método de fábrica y registra la solicitud.
     */
    public final SolicitudSoporte registrarSolicitud(String descripcion, String equipo) {
        consecutivo++;
        String folio = String.format("%s-%04d", obtenerPrefijoFolio(), consecutivo);
        SolicitudSoporte solicitud = crearSolicitud(folio, descripcion, equipo);
        historial.add(solicitud);
        return solicitud;
    }

    /** Solicitudes registradas por este creador (solo lectura). */
    public List<SolicitudSoporte> obtenerHistorial() {
        return Collections.unmodifiableList(historial);
    }
}
