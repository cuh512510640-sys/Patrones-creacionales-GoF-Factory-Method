package soporte.creador;

import soporte.producto.SolicitudHardware;
import soporte.producto.SolicitudSoporte;

/**
 * CREADOR CONCRETO: sobrescribe el método de fábrica para crear
 * solicitudes de tipo Hardware.
 */
public class CreadorSolicitudHardware extends CreadorSolicitud {

    @Override
    protected SolicitudSoporte crearSolicitud(String folio, String descripcion, String equipo) {
        return new SolicitudHardware(folio, descripcion, equipo);
    }

    @Override
    protected String obtenerPrefijoFolio() {
        return "HW";
    }
}
