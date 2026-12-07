package soporte;

import soporte.cliente.ModuloRecepcion;
import soporte.creador.CreadorSolicitud;
import soporte.creador.CreadorSolicitudHardware;
import soporte.creador.CreadorSolicitudRed;
import soporte.creador.CreadorSolicitudSoftware;

/**
 * Punto de entrada. Simula tres reportes en los laboratorios de informática.
 * Aquí (configuración) se elige la variante del creador; el cliente no cambia.
 */
public class Principal {

    public static void main(String[] args) {
        System.out.println("=== Sistema de Gestión de Soporte Técnico - Laboratorios de Informática ===");
        System.out.println("=== Patrón Factory Method ===\n");

        reportar(new CreadorSolicitudHardware(), "La computadora no enciende", "LAB-1 / PC-07");
        reportar(new CreadorSolicitudSoftware(), "No abre NetBeans, marca error de licencia", "LAB-2 / PC-14");
        reportar(new CreadorSolicitudRed(), "Ningún equipo del laboratorio tiene internet", "LAB-3 / Todo el laboratorio");
    }

    private static void reportar(CreadorSolicitud creador, String descripcion, String equipo) {
        ModuloRecepcion recepcion = new ModuloRecepcion(creador);
        recepcion.reportarFalla(descripcion, equipo);
    }
}
