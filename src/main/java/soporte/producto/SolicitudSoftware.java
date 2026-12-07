package soporte.producto;

/**
 * PRODUCTO CONCRETO: problema con programas, licencias o sistema operativo.
 */
public class SolicitudSoftware extends SolicitudBase {

    public SolicitudSoftware(String folio, String descripcion, String equipo) {
        super(folio, descripcion, equipo);
    }

    @Override
    public String obtenerTipo() {
        return "Software";
    }

    @Override
    public String obtenerAreaResponsable() {
        return "Soporte de aplicaciones";
    }

    @Override
    public Prioridad obtenerPrioridad() {
        return Prioridad.BAJA;
    }

    @Override
    public int obtenerHorasMaximasRespuesta() {
        return 48;
    }

    @Override
    public String obtenerPasosDiagnostico() {
        return "Verificar versión y licencia; reinstalar o actualizar el programa.";
    }
}
