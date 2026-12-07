package soporte.cliente;

import soporte.creador.CreadorSolicitud;
import soporte.producto.SolicitudSoporte;

/**
 * CLIENTE del patrón.
 *
 * Representa la ventanilla (o formulario) donde el usuario del laboratorio
 * reporta una falla. Recibe un {@link CreadorSolicitud} y solo conoce la
 * interfaz {@link SolicitudSoporte}: nunca usa "new" sobre un producto concreto.
 */
public class ModuloRecepcion {

    private final CreadorSolicitud creador;

    public ModuloRecepcion(CreadorSolicitud creador) {
        if (creador == null) {
            throw new IllegalArgumentException("Se necesita un creador de solicitudes.");
        }
        this.creador = creador;
    }

    /**
     * Caso de uso: registrar una solicitud de soporte técnico.
     *
     * @return la solicitud creada, vista como abstracción
     */
    public SolicitudSoporte reportarFalla(String descripcion, String equipo) {
        SolicitudSoporte solicitud = creador.registrarSolicitud(descripcion, equipo);
        System.out.println("Solicitud registrada correctamente:");
        System.out.println(solicitud.generarResumen());
        System.out.println();
        return solicitud;
    }
}
