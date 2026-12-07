package soporte.producto;

/**
 * PRODUCTO CONCRETO: falla física en un equipo (no enciende, teclado, monitor...).
 */
public class SolicitudHardware extends SolicitudBase {

    public SolicitudHardware(String folio, String descripcion, String equipo) {
        super(folio, descripcion, equipo);
    }

    @Override
    public String obtenerTipo() {
        return "Hardware";
    }

    @Override
    public String obtenerAreaResponsable() {
        return "Mantenimiento de equipos";
    }

    @Override
    public Prioridad obtenerPrioridad() {
        return Prioridad.MEDIA;
    }

    @Override
    public int obtenerHorasMaximasRespuesta() {
        return 24;
    }

    @Override
    public String obtenerPasosDiagnostico() {
        return "Revisar alimentación eléctrica, cables y componentes; reemplazar pieza si es necesario.";
    }
}
