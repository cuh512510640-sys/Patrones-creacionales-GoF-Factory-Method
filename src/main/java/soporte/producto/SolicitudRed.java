package soporte.producto;

/**
 * PRODUCTO CONCRETO: sin internet, sin acceso a la red del laboratorio.
 * Es la más urgente porque suele afectar a todo un laboratorio.
 */
public class SolicitudRed extends SolicitudBase {

    public SolicitudRed(String folio, String descripcion, String equipo) {
        super(folio, descripcion, equipo);
    }

    @Override
    public String obtenerTipo() {
        return "Red";
    }

    @Override
    public String obtenerAreaResponsable() {
        return "Redes y telecomunicaciones";
    }

    @Override
    public Prioridad obtenerPrioridad() {
        return Prioridad.ALTA;
    }

    @Override
    public int obtenerHorasMaximasRespuesta() {
        return 4;
    }

    @Override
    public String obtenerPasosDiagnostico() {
        return "Probar conectividad (ping), revisar switch del laboratorio y configuración IP.";
    }
}
