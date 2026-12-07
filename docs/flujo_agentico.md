# Flujo agéntico — Factory Method

Documento que describe el flujo de trabajo asistido por inteligencia artificial que se usó para construir este caso de uso, y la validación humana que hizo el equipo.

## 1. Objetivo

Construir, con apoyo de un agente de IA, un caso de uso en Java del proyecto personal (**Sistema de Gestión de Soporte Técnico para Laboratorios de Informática**) que aplique el patrón **Factory Method**, cumpliendo los criterios de aceptación de la actividad: creador abstracto con método de fábrica, al menos dos creadores concretos, cliente desacoplado de los productos concretos, pruebas automatizadas y documentación (README, UML e infografía).

## 2. Entradas

| Entrada | Descripción |
|---|---|
| Instrucciones de la actividad | Criterios de aceptación y entregables obligatorios publicados en Classroom |
| SRS v0.1 del proyecto | Requisitos del sistema de soporte técnico (tipos de solicitud, prioridades, laboratorios) |
| Infografía de referencia | Material adjunto por el docente sobre Factory Method |
| Convenciones del equipo | Nombres, variables y mensajes en español; código organizado en carpetas; Java 17 + Maven |

## 3. Agentes y herramientas utilizadas

| Herramienta | Uso en el flujo |
|---|---|
| **Claude (asistente de IA, modo agente)** | Análisis del caso de uso, propuesta del diseño, generación de código, pruebas, diagramas y documentación |
| **OpenJDK 21 / javac** | Compilación del código |
| **JUnit 4.13.2** | Pruebas automatizadas |
| **Apache Maven** | Gestión de dependencias y ejecución de `mvn test` |
| **PlantUML** (fuentes `.puml`) | Definición de los diagramas de clases y secuencia |
| **Graphviz y Matplotlib** | Exportación de los diagramas a PNG/SVG y elaboración de la infografía |
| **Git / GitHub** | Control de versiones y publicación del repositorio |

## 4. Pasos del flujo

```
[Instrucciones + SRS] → 1. Análisis → 2. Diseño → 3. Código → 4. Pruebas → 5. UML → 6. Documentación → 7. Revisión humana → 8. Publicación
```

1. **Análisis del problema.** Se pidió al agente identificar, dentro del SRS, un caso de uso donde existan «variantes» que creen productos distintos. Se eligió *Registrar solicitud de soporte*, con las variantes Hardware, Software y Red.
2. **Diseño de roles.** El agente propuso la asignación de roles GoF: `SolicitudSoporte` (Producto), `SolicitudHardware/Software/Red` (Productos concretos), `CreadorSolicitud` (Creador con el método de fábrica `crearSolicitud`), tres creadores concretos y `ModuloRecepcion` (Cliente).
3. **Generación del código.** El agente escribió las clases en `src/main/java/soporte/` separadas en las carpetas `producto`, `creador` y `cliente`, con comentarios Javadoc que marcan el rol de cada clase.
4. **Pruebas automatizadas.** El agente generó `FactoryMethodTest.java` con 12 pruebas, una o más por cada criterio de aceptación (uso de reflexión para comprobar que el creador y su método son abstractos, prueba de cada creador, contrato del producto y desacoplamiento del cliente). Se compiló y ejecutó hasta obtener **12/12 pruebas aprobadas**.
5. **Diagramas UML.** El agente escribió los archivos fuente `diagrama_clases.puml` y `diagrama_secuencia.puml` y los exportó a PNG y SVG en `docs/uml/`. Se revisaron visualmente y se corrigió la distribución de elementos que se encimaban.
6. **Documentación.** El agente redactó el `README.md` (problema, caso de uso, roles, diferencia con Simple Factory, estructura, requisitos, ejecución y pruebas), este documento y la infografía `docs/infografia_patron.png`.
7. **Revisión humana** (ver sección 6).
8. **Publicación.** Se inicializó el repositorio Git, se hizo commit y se subió a GitHub; la URL se entregó en Classroom.

## 5. Archivos generados

| Archivo | Contenido |
|---|---|
| `src/main/java/soporte/producto/*.java` | Producto, productos concretos, clase base y enum `Prioridad` |
| `src/main/java/soporte/creador/*.java` | Creador abstracto y 3 creadores concretos |
| `src/main/java/soporte/cliente/ModuloRecepcion.java` | Cliente |
| `src/main/java/soporte/Principal.java` | Demostración ejecutable |
| `src/test/java/soporte/FactoryMethodTest.java` | 12 pruebas JUnit |
| `pom.xml` | Configuración Maven |
| `README.md` | Documentación principal |
| `docs/uml/diagrama_clases.puml` / `.png` / `.svg` | Diagrama de clases con roles del patrón |
| `docs/uml/diagrama_secuencia.puml` / `.png` / `.svg` | Diagrama de secuencia del caso de uso |
| `docs/infografia_patron.png` | Infografía: definición, funcionamiento, cuándo usarlo, ventajas y limitaciones |
| `docs/flujo_agentico.md` | Este documento |

## 6. Validación humana

El equipo revisó y aprobó cada resultado del agente antes de publicarlo:

| Punto revisado | Cómo se validó | Resultado |
|---|---|---|
| El caso de uso corresponde al proyecto personal | Se comparó con el SRS v0.1 (tipos de solicitud y prioridades) | ✅ Aprobado |
| Roles del patrón correctos | Se comparó con la definición GoF y la infografía de referencia: la decisión de qué producto crear está en las subclases, no en un `switch` | ✅ Aprobado |
| El cliente no instancia productos concretos | Revisión manual de `ModuloRecepcion.java` + prueba automática que lo verifica | ✅ Aprobado |
| Nombres, variables y mensajes en español | Revisión manual de todo el código | ✅ Aprobado |
| El programa se ejecuta | Se corrió `java -cp target/classes soporte.Principal` y se comparó la salida con la del README | ✅ Aprobado |
| Las pruebas pasan | Se ejecutó `mvn test`: 12 pruebas, 0 fallos | ✅ Aprobado |
| Diagramas UML coinciden con el código | Se comparó cada clase, método y relación de los diagramas con el código fuente | ✅ Aprobado |
| Infografía | El equipo revisó el contenido (definición, funcionamiento, cuándo usarlo, ventajas, limitaciones) y ajustó redacción | ✅ Aprobado |

**Decisiones tomadas por el equipo (no por el agente):** elegir el caso de uso, aceptar las tres variantes (Hardware, Software, Red), fijar las prioridades y tiempos de respuesta (Red = ALTA / 4 h, Hardware = MEDIA / 24 h, Software = BAJA / 48 h) y aprobar la versión final antes de subirla.
