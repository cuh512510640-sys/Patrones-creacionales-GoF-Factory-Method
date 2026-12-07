package soporte;

import org.junit.Test;
import soporte.cliente.ModuloRecepcion;
import soporte.creador.CreadorSolicitud;
import soporte.creador.CreadorSolicitudHardware;
import soporte.creador.CreadorSolicitudRed;
import soporte.creador.CreadorSolicitudSoftware;
import soporte.producto.Prioridad;
import soporte.producto.SolicitudBase;
import soporte.producto.SolicitudHardware;
import soporte.producto.SolicitudRed;
import soporte.producto.SolicitudSoftware;
import soporte.producto.SolicitudSoporte;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.Assert.*;

/**
 * Pruebas de los criterios de aceptación del patrón Factory Method.
 */
public class FactoryMethodTest {

    // ---------- Criterio 1: creador abstracto con método de fábrica + creadores concretos ----------

    @Test
    public void creadorEsAbstractoYDeclaraMetodoDeFabricaAbstracto() throws Exception {
        assertTrue("CreadorSolicitud debe ser abstracta",
                Modifier.isAbstract(CreadorSolicitud.class.getModifiers()));
        Method fabrica = CreadorSolicitud.class.getDeclaredMethod(
                "crearSolicitud", String.class, String.class, String.class);
        assertTrue("crearSolicitud debe ser abstracto", Modifier.isAbstract(fabrica.getModifiers()));
        assertEquals("El método de fábrica devuelve la abstracción del producto",
                SolicitudSoporte.class, fabrica.getReturnType());
    }

    @Test
    public void hayAlMenosDosCreadoresConcretosQueSobrescribenElMetodoDeFabrica() throws Exception {
        Class<?>[] concretos = {CreadorSolicitudHardware.class, CreadorSolicitudSoftware.class, CreadorSolicitudRed.class};
        for (Class<?> c : concretos) {
            assertTrue(c.getSimpleName() + " debe heredar de CreadorSolicitud",
                    CreadorSolicitud.class.isAssignableFrom(c));
            assertFalse(c.getSimpleName() + " debe ser concreta", Modifier.isAbstract(c.getModifiers()));
            Method m = c.getDeclaredMethod("crearSolicitud", String.class, String.class, String.class);
            assertEquals("Lo sobrescribe la propia subclase", c, m.getDeclaringClass());
        }
    }

    // ---------- Criterio 3: probar cada creador y el contrato del producto ----------

    @Test
    public void creadorHardwareCreaSolicitudHardware() {
        SolicitudSoporte s = new CreadorSolicitudHardware().registrarSolicitud("No enciende", "LAB-1 / PC-07");
        assertTrue(s instanceof SolicitudHardware);
        assertEquals("Hardware", s.obtenerTipo());
        assertEquals(Prioridad.MEDIA, s.obtenerPrioridad());
        assertEquals("HW-0001", s.obtenerFolio());
        verificarContrato(s, "No enciende", "LAB-1 / PC-07");
    }

    @Test
    public void creadorSoftwareCreaSolicitudSoftware() {
        SolicitudSoporte s = new CreadorSolicitudSoftware().registrarSolicitud("Error de licencia", "LAB-2 / PC-14");
        assertTrue(s instanceof SolicitudSoftware);
        assertEquals("Software", s.obtenerTipo());
        assertEquals(Prioridad.BAJA, s.obtenerPrioridad());
        assertEquals("SW-0001", s.obtenerFolio());
        verificarContrato(s, "Error de licencia", "LAB-2 / PC-14");
    }

    @Test
    public void creadorRedCreaSolicitudRed() {
        SolicitudSoporte s = new CreadorSolicitudRed().registrarSolicitud("Sin internet", "LAB-3");
        assertTrue(s instanceof SolicitudRed);
        assertEquals("Red", s.obtenerTipo());
        assertEquals(Prioridad.ALTA, s.obtenerPrioridad());
        assertEquals("RED-0001", s.obtenerFolio());
        verificarContrato(s, "Sin internet", "LAB-3");
    }

    @Test
    public void cadaCreadorGeneraFoliosConsecutivosYGuardaHistorial() {
        CreadorSolicitud creador = new CreadorSolicitudRed();
        creador.registrarSolicitud("Falla 1", "LAB-1");
        SolicitudSoporte segunda = creador.registrarSolicitud("Falla 2", "LAB-2");
        assertEquals("RED-0002", segunda.obtenerFolio());
        assertEquals(2, creador.obtenerHistorial().size());
    }

    @Test(expected = IllegalArgumentException.class)
    public void elProductoRechazaDescripcionVacia() {
        new CreadorSolicitudHardware().registrarSolicitud("   ", "LAB-1");
    }

    @Test(expected = IllegalArgumentException.class)
    public void elProductoRechazaEquipoVacio() {
        new CreadorSolicitudSoftware().registrarSolicitud("No abre Word", "");
    }

    /** Contrato común que toda SolicitudSoporte debe cumplir. */
    private void verificarContrato(SolicitudSoporte s, String descripcion, String equipo) {
        assertNotNull(s);
        assertNotNull(s.obtenerFolio());
        assertFalse(s.obtenerTipo().isBlank());
        assertFalse(s.obtenerAreaResponsable().isBlank());
        assertNotNull(s.obtenerPrioridad());
        assertTrue("Horas de respuesta positivas", s.obtenerHorasMaximasRespuesta() > 0);
        assertFalse(s.obtenerPasosDiagnostico().isBlank());
        assertEquals(descripcion, s.obtenerDescripcion());
        assertEquals(equipo, s.obtenerEquipo());
        assertTrue(s.generarResumen().contains(s.obtenerFolio()));
    }

    // ---------- Criterio 2: el cliente usa la abstracción y no instancia productos concretos ----------

    @Test
    public void clienteFuncionaConCualquierCreadorYDevuelveLaAbstraccion() throws Exception {
        CreadorSolicitud[] creadores = {new CreadorSolicitudHardware(), new CreadorSolicitudSoftware(), new CreadorSolicitudRed()};
        for (CreadorSolicitud c : creadores) {
            SolicitudSoporte s = new ModuloRecepcion(c).reportarFalla("Falla de prueba", "LAB-9");
            assertNotNull(s);
        }
        Method reportar = ModuloRecepcion.class.getMethod("reportarFalla", String.class, String.class);
        assertEquals(SolicitudSoporte.class, reportar.getReturnType());
    }

    @Test
    public void clienteAceptaUnCreadorNuevoSinModificarse() {
        // Variante nueva (p. ej. solicitudes de proyector) creada solo para la prueba
        CreadorSolicitud creadorProyector = new CreadorSolicitud() {
            @Override
            protected SolicitudSoporte crearSolicitud(String folio, String descripcion, String equipo) {
                return new SolicitudBase(folio, descripcion, equipo) {
                    public String obtenerTipo() { return "Proyector"; }
                    public String obtenerAreaResponsable() { return "Audiovisual"; }
                    public Prioridad obtenerPrioridad() { return Prioridad.MEDIA; }
                    public int obtenerHorasMaximasRespuesta() { return 8; }
                    public String obtenerPasosDiagnostico() { return "Revisar cable HDMI."; }
                };
            }

            @Override
            protected String obtenerPrefijoFolio() {
                return "PRY";
            }
        };
        SolicitudSoporte s = new ModuloRecepcion(creadorProyector).reportarFalla("No proyecta", "LAB-4");
        assertEquals("Proyector", s.obtenerTipo());
        assertEquals("PRY-0001", s.obtenerFolio());
    }

    @Test
    public void codigoDelClienteNoInstanciaNiImportaProductosConcretos() throws Exception {
        String codigo = Files.readString(Path.of("src/main/java/soporte/cliente/ModuloRecepcion.java"));
        for (String concreto : new String[]{"SolicitudHardware", "SolicitudSoftware", "SolicitudRed"}) {
            assertFalse("El cliente no debe mencionar " + concreto, codigo.contains(concreto));
        }
        assertFalse("El cliente no debe usar new sobre productos", codigo.matches("(?s).*new\\s+Solicitud.*"));
    }

    @Test(expected = IllegalArgumentException.class)
    public void clienteExigeUnCreador() {
        new ModuloRecepcion(null);
    }
}
