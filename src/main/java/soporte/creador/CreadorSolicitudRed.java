package soporte.creador;

import soporte.producto.SolicitudRed;
import soporte.producto.SolicitudSoporte;

/**
 * CREADOR CONCRETO: sobrescribe el método de fábrica para crear
 * solicitudes de tipo Red.
 */
public class CreadorSolicitudRed extends CreadorSolicitud {

    @Override
    protected SolicitudSoporte crearSolicitud(String folio, String descripcion, String equipo) {
        return new SolicitudRed(folio, descripcion, equipo);
    }

    @Override
    protected String obtenerPrefijoFolio() {
        return "RED";
    }
}
