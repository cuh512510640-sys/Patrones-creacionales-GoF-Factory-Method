package soporte.producto;

/**
 * Clase base con los datos comunes de toda solicitud.
 * Valida que la información obligatoria no venga vacía.
 */
public abstract class SolicitudBase implements SolicitudSoporte {

    private final String folio;
    private final String descripcion;
    private final String equipo;

    protected SolicitudBase(String folio, String descripcion, String equipo) {
        if (folio == null || folio.isBlank()) {
            throw new IllegalArgumentException("El folio es obligatorio.");
        }
        if (descripcion == null || descripcion.isBlank()) {
            throw new IllegalArgumentException("La descripción del problema es obligatoria.");
        }
        if (equipo == null || equipo.isBlank()) {
            throw new IllegalArgumentException("El equipo o laboratorio es obligatorio.");
        }
        this.folio = folio;
        this.descripcion = descripcion.trim();
        this.equipo = equipo.trim();
    }

    @Override
    public String obtenerFolio() {
        return folio;
    }

    @Override
    public String obtenerDescripcion() {
        return descripcion;
    }

    @Override
    public String obtenerEquipo() {
        return equipo;
    }
}
