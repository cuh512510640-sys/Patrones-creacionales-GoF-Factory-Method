package soporte.producto;

/**
 * PRODUCTO (rol del patrón Factory Method).
 *
 * Contrato que cumplen todas las solicitudes de soporte técnico del
 * laboratorio. El cliente trabaja solo con esta interfaz y nunca con
 * las clases concretas.
 */
public interface SolicitudSoporte {

    /** Folio único de la solicitud, por ejemplo "HW-0001". */
    String obtenerFolio();

    /** Tipo de solicitud: Hardware, Software o Red. */
    String obtenerTipo();

    /** Área del departamento de sistemas que atenderá la solicitud. */
    String obtenerAreaResponsable();

    /** Prioridad con la que se atiende. */
    Prioridad obtenerPrioridad();

    /** Tiempo máximo de respuesta comprometido, en horas. */
    int obtenerHorasMaximasRespuesta();

    /** Descripción del problema escrita por el usuario. */
    String obtenerDescripcion();

    /** Equipo o laboratorio afectado, por ejemplo "LAB-2 / PC-14". */
    String obtenerEquipo();

    /** Pasos iniciales que el técnico debe seguir. */
    String obtenerPasosDiagnostico();

    /** Resumen legible para mostrar en pantalla o en reportes. */
    default String generarResumen() {
        return String.format("[%s] %s | Equipo: %s | Área: %s | Prioridad: %s | Respuesta máx.: %d h%n   Problema: %s%n   Diagnóstico: %s",
                obtenerFolio(), obtenerTipo(), obtenerEquipo(), obtenerAreaResponsable(),
                obtenerPrioridad(), obtenerHorasMaximasRespuesta(),
                obtenerDescripcion(), obtenerPasosDiagnostico());
    }
}
