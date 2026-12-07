# Factory Method — Sistema de Gestión de Soporte Técnico

Implementación en Java del patrón de diseño creacional **Factory Method (GoF)** aplicado a un caso de uso del proyecto personal de la materia de Ingeniería de Software: el **Sistema de Gestión de Solicitudes de Soporte Técnico para los Laboratorios de Informática** de un centro universitario.

---

## 1. Problema

En los laboratorios se reportan fallas de distinto tipo: **hardware** (un equipo no enciende), **software** (un programa no abre o la licencia venció) y **red** (no hay internet). Cada tipo de solicitud se atiende de forma diferente: cambia el área responsable, la prioridad, el tiempo máximo de respuesta y los pasos de diagnóstico.

Si el módulo que recibe los reportes creara las solicitudes con `new SolicitudHardware()`, `new SolicitudRed()`, etc., quedaría acoplado a todas las clases concretas y habría que modificarlo cada vez que se agregue un tipo nuevo (por ejemplo, fallas de proyector).

## 2. Caso de uso: «Registrar solicitud de soporte»

| Elemento | Descripción |
|---|---|
| Actor | Usuario del laboratorio (alumno o docente) |
| Precondición | El laboratorio tiene configurada su variante de recepción (Hardware, Software o Red) |
| Flujo principal | 1. El usuario reporta la falla con una descripción y el equipo afectado. 2. El sistema genera un folio. 3. El sistema crea la solicitud del tipo correcto. 4. El sistema le asigna área, prioridad y tiempo de respuesta. 5. El sistema muestra el resumen de la solicitud registrada. |
| Flujo alterno | Si la descripción o el equipo vienen vacíos, el sistema rechaza el registro (`IllegalArgumentException`). |
| Postcondición | La solicitud queda en el historial del creador con un folio consecutivo (`HW-0001`, `SW-0001`, `RED-0001`...). |

## 3. Patrón aplicado: Factory Method

**Definición:** define un método para crear un objeto, pero deja que las subclases decidan qué clase concreta instanciar.

### Identificación de roles

| Rol GoF | Clase del proyecto | Ubicación |
|---|---|---|
| **Producto** | `SolicitudSoporte` (interfaz) | `producto/` |
| **Productos concretos** | `SolicitudHardware`, `SolicitudSoftware`, `SolicitudRed` (heredan de `SolicitudBase`) | `producto/` |
| **Creador** (abstracto) | `CreadorSolicitud`, con el método de fábrica `crearSolicitud(...)` | `creador/` |
| **Creadores concretos** | `CreadorSolicitudHardware`, `CreadorSolicitudSoftware`, `CreadorSolicitudRed` | `creador/` |
| **Cliente** | `ModuloRecepcion` | `cliente/` |

- El **método de fábrica** es `protected abstract SolicitudSoporte crearSolicitud(String folio, String descripcion, String equipo)`.
- La operación del caso de uso, `registrarSolicitud(...)`, está en el creador abstracto: genera el folio, **llama al método de fábrica** y guarda la solicitud en el historial, sin saber qué producto concreto se creó.
- `ModuloRecepcion` recibe un `CreadorSolicitud` y solo trabaja con la interfaz `SolicitudSoporte`; **nunca instancia productos concretos**.

### Factory Method vs. Simple Factory

| | Simple Factory | Factory Method (este proyecto) |
|---|---|---|
| ¿Quién decide qué crear? | **Una sola clase** con un `if`/`switch` (p. ej. `FabricaSolicitudes.crear("RED")`) | **Cada subclase** del creador, sobrescribiendo el método de fábrica |
| ¿Usa herencia? | No; suele ser un método estático | Sí; creador abstracto + creadores concretos |
| Agregar un tipo nuevo | Hay que **modificar** el `switch` de la fábrica | Se **agrega** una subclase nueva, sin tocar el código existente (principio Abierto/Cerrado) |
| ¿Es patrón GoF? | No, es una técnica o «idioma» de programación | Sí, es uno de los 5 patrones creacionales GoF |

Ejemplo de lo que **no** hicimos (Simple Factory):

```java
// Simple Factory: una clase decide con un switch
public static SolicitudSoporte crear(String tipo, ...) {
    switch (tipo) {
        case "HW":  return new SolicitudHardware(...);
        case "RED": return new SolicitudRed(...);
        default:    throw new IllegalArgumentException();
    }
}
```

En nuestro Factory Method, `CreadorSolicitudRed` simplemente sobrescribe `crearSolicitud()` y devuelve `new SolicitudRed(...)`.

## 4. Estructura de carpetas

```
Patrones-creacionales-GoF-Factory-Method/
├── pom.xml                         # Configuración Maven (Java 17 + JUnit 4)
├── README.md                       # Este documento
├── .gitignore
├── src/
│   ├── main/java/soporte/
│   │   ├── Principal.java          # Punto de entrada (demostración)
│   │   ├── cliente/
│   │   │   └── ModuloRecepcion.java            # CLIENTE
│   │   ├── creador/
│   │   │   ├── CreadorSolicitud.java           # CREADOR abstracto (método de fábrica)
│   │   │   ├── CreadorSolicitudHardware.java   # CREADOR concreto
│   │   │   ├── CreadorSolicitudSoftware.java   # CREADOR concreto
│   │   │   └── CreadorSolicitudRed.java        # CREADOR concreto
│   │   └── producto/
│   │       ├── SolicitudSoporte.java           # PRODUCTO (interfaz)
│   │       ├── SolicitudBase.java              # Datos y validaciones comunes
│   │       ├── SolicitudHardware.java          # PRODUCTO concreto
│   │       ├── SolicitudSoftware.java          # PRODUCTO concreto
│   │       ├── SolicitudRed.java               # PRODUCTO concreto
│   │       └── Prioridad.java                  # Enum BAJA / MEDIA / ALTA
│   └── test/java/soporte/
│       └── FactoryMethodTest.java              # Pruebas de los criterios de aceptación
└── docs/
    ├── flujo_agentico.md           # Flujo de trabajo asistido por IA
    ├── infografia_patron.png       # Infografía del patrón
    └── uml/
        ├── diagrama_clases.puml    # Fuente PlantUML
        ├── diagrama_clases.png / .svg
        ├── diagrama_secuencia.puml # Fuente PlantUML
        └── diagrama_secuencia.png / .svg
```

## 5. Requisitos

- **Java JDK 17** o superior (probado con OpenJDK 21).
- **Apache Maven 3.8+** (descarga JUnit 4.13.2 automáticamente).
- Opcional: extensión PlantUML (VS Code / IntelliJ) para regenerar los diagramas desde los `.puml`.

## 6. Instrucciones para ejecutar

Clonar el repositorio:

```bash
git clone https://github.com/cuh512510640-sys/Patrones-creacionales-GoF-Factory-Method.git
cd Patrones-creacionales-GoF-Factory-Method
```

Compilar y ejecutar la demostración:

```bash
mvn compile
java -cp target/classes soporte.Principal
```

> En Windows, si los acentos se ven mal en la consola, ejecute antes `chcp 65001` o use
> `java -Dstdout.encoding=UTF-8 -cp target/classes soporte.Principal`.

Salida esperada:

```
=== Sistema de Gestión de Soporte Técnico - Laboratorios de Informática ===
=== Patrón Factory Method ===

Solicitud registrada correctamente:
[HW-0001] Hardware | Equipo: LAB-1 / PC-07 | Área: Mantenimiento de equipos | Prioridad: MEDIA | Respuesta máx.: 24 h
   Problema: La computadora no enciende
   Diagnóstico: Revisar alimentación eléctrica, cables y componentes; reemplazar pieza si es necesario.

Solicitud registrada correctamente:
[SW-0001] Software | Equipo: LAB-2 / PC-14 | Área: Soporte de aplicaciones | Prioridad: BAJA | Respuesta máx.: 48 h
   Problema: No abre NetBeans, marca error de licencia
   Diagnóstico: Verificar versión y licencia; reinstalar o actualizar el programa.

Solicitud registrada correctamente:
[RED-0001] Red | Equipo: LAB-3 / Todo el laboratorio | Área: Redes y telecomunicaciones | Prioridad: ALTA | Respuesta máx.: 4 h
   Problema: Ningún equipo del laboratorio tiene internet
   Diagnóstico: Probar conectividad (ping), revisar switch del laboratorio y configuración IP.
```

## 7. Pruebas automatizadas

Comando:

```bash
mvn test
```

Resultado:

```
-------------------------------------------------------
 T E S T S
-------------------------------------------------------
Running soporte.FactoryMethodTest
Tests run: 12, Failures: 0, Errors: 0, Skipped: 0

BUILD SUCCESS
```

### Pruebas por criterio de aceptación

| Criterio | Prueba(s) en `FactoryMethodTest` |
|---|---|
| Creador abstracto con método de fábrica | `creadorEsAbstractoYDeclaraMetodoDeFabricaAbstracto` |
| Al menos dos creadores concretos que deciden el producto | `hayAlMenosDosCreadoresConcretosQueSobrescribenElMetodoDeFabrica` |
| Probar cada creador | `creadorHardwareCreaSolicitudHardware`, `creadorSoftwareCreaSolicitudSoftware`, `creadorRedCreaSolicitudRed` |
| El producto cumple el contrato esperado | `verificarContrato(...)` (usado en las 3 pruebas anteriores), `cadaCreadorGeneraFoliosConsecutivosYGuardaHistorial`, `elProductoRechazaDescripcionVacia`, `elProductoRechazaEquipoVacio` |
| El cliente usa la abstracción y no instancia productos concretos | `clienteFuncionaConCualquierCreadorYDevuelveLaAbstraccion`, `clienteAceptaUnCreadorNuevoSinModificarse`, `codigoDelClienteNoInstanciaNiImportaProductosConcretos`, `clienteExigeUnCreador` |

## 8. Diagramas UML

| Diagrama | Fuente | Imagen |
|---|---|---|
| Clases (roles del patrón) | [`docs/uml/diagrama_clases.puml`](docs/uml/diagrama_clases.puml) | ![Diagrama de clases](docs/uml/diagrama_clases.png) |
| Secuencia del caso de uso | [`docs/uml/diagrama_secuencia.puml`](docs/uml/diagrama_secuencia.puml) | ![Diagrama de secuencia](docs/uml/diagrama_secuencia.png) |

## 9. Documentación adicional

- [Flujo agéntico](docs/flujo_agentico.md)
- [Infografía del patrón](docs/infografia_patron.png)
