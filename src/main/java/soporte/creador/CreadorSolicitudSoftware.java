package soporte.creador;

import soporte.producto.SolicitudSoftware;
import soporte.producto.SolicitudSoporte;

/**
 * CREADOR CONCRETO: sobrescribe el método de fábrica para crear
 * solicitudes de tipo Software.
 */
public class CreadorSolicitudSoftware extends CreadorSolicitud {

    @Override
    protected SolicitudSoporte crearSolicitud(String folio, String descripcion, String equipo) {
        return new SolicitudSoftware(folio, descripcion, equipo);
    }

    @Override
    protected String obtenerPrefijoFolio() {
        return "SW";
    }
}
