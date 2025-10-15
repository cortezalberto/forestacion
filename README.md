# fORESTACION - Sistema de Gestión Forestal

![Java](https://img.shields.io/badge/Java-17+-orange?style=flat&logo=java)
![Architecture](https://img.shields.io/badge/Architecture-Entity--Service-blue?style=flat)
![Concurrency](https://img.shields.io/badge/Concurrency-ExecutorService-green?style=flat)
![Status](https://img.shields.io/badge/Status-Production%20Ready-success?style=flat)

## Tabla de Contenidos

- [Descripción General](#descripción-general)
- [Contexto del Proyecto](#contexto-del-proyecto)
- [Características Principales](#características-principales)
- [Arquitectura del Sistema](#arquitectura-del-sistema)
- [Tecnologías y Patrones](#tecnologías-y-patrones)
- [Estructura del Proyecto](#estructura-del-proyecto)
- [Modelo de Dominio](#modelo-de-dominio)
- [Instalación y Configuración](#instalación-y-configuración)
- [Guía de Uso](#guía-de-uso)
- [Documentación Técnica](#documentación-técnica)
- [Contribución](#contribución)
- [Licencia](#licencia)

---

## Descripción General

**fORESTACION** es un sistema integral de gestión forestal desarrollado en Java que permite administrar plantaciones agrícolas y forestales de manera profesional y eficiente. El sistema proporciona herramientas para:

- Gestión de tierras y plantaciones
- Control de cultivos (árboles y hortalizas)
- Sistema de riego automatizado con sensores
- Gestión de personal y tareas
- Persistencia de datos en disco
- Monitoreo en tiempo real de condiciones ambientales

El proyecto implementa un patrón arquitectónico **Entity-Service** estricto, separando completamente la lógica de negocio del estado de las entidades, lo que garantiza un código mantenible, escalable y fácil de testear.

---

## Contexto del Proyecto

### ¿Qué problema resuelve?

En la gestión de fincas forestales y agrícolas modernas, es crítico contar con un sistema que permita:

1. **Control preciso de recursos**: Gestionar superficie disponible, agua, y cultivos plantados con validaciones automáticas.
2. **Automatización del riego**: Monitorear condiciones ambientales (temperatura, humedad) para regar de forma inteligente.
3. **Trazabilidad**: Mantener registros forestales catastrales con información completa de propietarios, terrenos y plantaciones.
4. **Gestión de personal**: Asignar tareas a trabajadores con control de aptitud médica y herramientas.
5. **Persistencia de datos**: Almacenar y recuperar información del sistema para continuidad operacional.

### ¿Para quién está diseñado?

- **Propietarios de fincas**: Gestionar múltiples plantaciones y cultivos.
- **Administradores agrícolas**: Controlar operaciones de plantación, riego, cosecha y fumigación.
- **Personal de campo**: Asignar y completar tareas de mantenimiento.
- **Desarrolladores**: Aprender patrones de arquitectura empresarial en Java.

### Caso de Uso Principal

Un propietario de finca forestal (ej. "Juan Pérez") necesita:

1. Registrar un terreno de 10,000 m² en el catastro forestal
2. Crear una plantación ("Finca del Madero") en ese terreno
3. Plantar diferentes cultivos (pinos, olivos, lechugas, zanahorias)
4. Activar un sistema de riego automatizado que monitoree temperatura y humedad
5. Asignar trabajadores con tareas específicas (desmalezar, abonar)
6. Fumigar y cosechar cultivos por tipo
7. Persistir toda la información para consultas futuras

**fORESTACION** resuelve este caso de uso de forma integral y automatizada.

---

## Características Principales

### 1. Gestión de Cultivos Polimórficos

- **Jerarquía de cultivos**: Interface `Cultivo` con implementaciones de `Arbol` (Pino, Olivo) y `Hortaliza` (Lechuga, Zanahoria)
- **Atributos específicos**: Cada cultivo tiene propiedades únicas (variedad de madera, tipo de aceituna, baby carrot, etc.)
- **Validación de superficie**: El sistema valida automáticamente que hay espacio suficiente antes de plantar

### 2. Sistema de Riego Automatizado Concurrente

- **Sensores en tiempo real**:
  - Sensor de temperatura (-25°C a 50°C)
  - Sensor de humedad (0% a 100%)
- **Control inteligente**: Activa riego cuando:
  - Temperatura: 8°C - 15°C
  - Humedad: < 50%
- **Gestión de recursos**: Detiene automáticamente el riego cuando el agua disponible cae por debajo de 10 litros
- **Concurrencia**: 3 threads independientes (temperatura, humedad, control) usando `ExecutorService`

### 3. Manejo Profesional de Excepciones

Jerarquía completa de excepciones checked:

- `ForestacionException` (base): Incluye código de error, mensaje técnico y mensaje para usuario
- `SuperficieInsuficienteException`: Cuando no hay espacio para plantar
- `AguaAgotadaException`: Cuando el agua es insuficiente (< 10L)
- `PersistenciaException`: Errores de lectura/escritura de archivos

Códigos de error estandarizados (ERROR 01-07) para diagnóstico preciso.

### 4. Gestión de Personal y Tareas

- **Trabajadores**: DNI, nombre, apto médico, lista de tareas
- **Apto Médico**: Certificación médica independiente con fecha de emisión y observaciones
- **Tareas**: Descripción, fecha, estado (pendiente/completada)
- **Herramientas**: Asignación de herramientas operativas a trabajadores

### 5. Registro Forestal Catastral

- **Información completa**: Padrón catastral, propietario, avalúo fiscal, domicilio
- **Relación tierra-plantación**: Vincula terrenos con sus plantaciones
- **Trazabilidad**: Visualización completa de datos de registro

### 6. Persistencia con Serialización

- **Almacenamiento en disco**: Serialización de objetos Java en archivos `.dat`
- **Organización**: Directorio `data/` con archivos por propietario
- **Lectura y escritura**: Métodos robustos con manejo de excepciones específicas

### 7. Operaciones Avanzadas de Negocio

- **Fumigación**: Aplicar insecticidas a cultivos específicos de una finca
- **Cosecha tipo-segura**: Cosechar cultivos por tipo usando generics (`Box<T extends Cultivo>`)
- **Empaquetado**: Empaquetar cultivos cosechados en cajas con contenido homogéneo

---

## Arquitectura del Sistema

### Patrón Entity-Service

El proyecto sigue estrictamente el patrón **Entity-Service** que separa:

#### **Entidades (POJOs puros)**
- Contienen **solo estado** (datos)
- Getters y Setters
- **Sin lógica de negocio**
- Implementan `Serializable` para persistencia

#### **Servicios (Lógica de negocio)**
- Contienen **toda la lógica** de operaciones
- Validaciones y cálculos
- Manejo de excepciones
- Orquestación de operaciones complejas

### Beneficios de esta Arquitectura

✅ **Separación de responsabilidades**: El código es más limpio y organizado
✅ **Testabilidad**: Servicios son fáciles de testear de forma aislada
✅ **Reutilización**: Servicios pueden usarse en diferentes contextos
✅ **Mantenibilidad**: Cambios en lógica no afectan estructuras de datos
✅ **Escalabilidad**: Fácil agregar nuevos cultivos y operaciones

### Diagrama de Arquitectura

```
┌─────────────────────────────────────────────────────────────┐
│                       CAPA DE NEGOCIO                       │
│  ┌───────────────┐  ┌───────────────┐  ┌────────────────┐ │
│  │ FincasService │  │RegistroForest │  │TrabajadorServ  │ │
│  └───────┬───────┘  └───────┬───────┘  └────────┬───────┘ │
│          │                  │                    │          │
│  ┌───────▼──────────────────▼────────────────────▼──────┐  │
│  │          CultivoServiceRegistry (Registry Pattern)    │  │
│  └───────────────────────────┬───────────────────────────┘  │
└──────────────────────────────┼──────────────────────────────┘
                               │
┌──────────────────────────────┼──────────────────────────────┐
│                   CAPA DE SERVICIOS ESPECÍFICOS             │
│  ┌──────────┐  ┌──────────┐  ┌──────────┐  ┌────────────┐ │
│  │PinoServ  │  │OlivoServ │  │LechugaSer│  │ZanahoriaS  │ │
│  └────┬─────┘  └────┬─────┘  └────┬─────┘  └─────┬──────┘ │
└───────┼─────────────┼─────────────┼──────────────┼─────────┘
        │             │             │              │
┌───────▼─────────────▼─────────────▼──────────────▼─────────┐
│                      CAPA DE ENTIDADES                      │
│  ┌──────┐  ┌──────┐  ┌────────┐  ┌──────────┐             │
│  │ Pino │  │Olivo │  │Lechuga │  │Zanahoria │             │
│  └──────┘  └──────┘  └────────┘  └──────────┘             │
│  ┌──────────────┐  ┌────────────┐  ┌──────────────────┐   │
│  │  Plantacion  │  │   Tierra   │  │RegistroForestal  │   │
│  └──────────────┘  └────────────┘  └──────────────────┘   │
│  ┌──────────────┐  ┌────────────┐  ┌──────────────────┐   │
│  │  Trabajador  │  │AptoMedico  │  │   Herramienta    │   │
│  └──────────────┘  └────────────┘  └──────────────────┘   │
└─────────────────────────────────────────────────────────────┘
```

### Sistema Concurrente de Riego

```
┌────────────────────────────────────────────────────────────┐
│                   ExecutorService (3 Threads)              │
│  ┌──────────────────┐  ┌──────────────────┐               │
│  │TemperaturaReader │  │  HumedadReader   │               │
│  │     Task         │  │      Task        │               │
│  │  (cada 2s)       │  │   (cada 3s)      │               │
│  └────────┬─────────┘  └────────┬─────────┘               │
│           │                     │                          │
│           └──────────┬──────────┘                          │
│                      │                                     │
│           ┌──────────▼──────────┐                          │
│           │  ControlRiegoTask   │                          │
│           │    (cada 2.5s)      │                          │
│           │                     │                          │
│           │ Lógica de riego:    │                          │
│           │ if (8°C ≤ T ≤ 15°C  │                          │
│           │    && H < 50%)      │                          │
│           │    then regar()     │                          │
│           └─────────────────────┘                          │
└────────────────────────────────────────────────────────────┘
```

---

## Tecnologías y Patrones

### Tecnologías

- **Lenguaje**: Java 17+
- **Concurrencia**: `java.util.concurrent.ExecutorService`
- **Serialización**: `java.io.ObjectOutputStream` / `ObjectInputStream`
- **Colecciones**: `ArrayList`, `Collections.unmodifiableList()` (vistas inmutables)
- **Atómicos**: `AtomicLong` para contadores thread-safe

### Patrones de Diseño

#### 1. Entity-Service Pattern
Separación completa entre entidades (datos) y servicios (lógica)

#### 2. Dependency Injection (DI)
Todos los servicios reciben dependencias vía constructor:
```java
public PlantacionService(CultivoServiceRegistry cultivoServiceRegistry) {
    this.cultivoServiceRegistry = cultivoServiceRegistry;
}
```

#### 3. Registry Pattern
`CultivoServiceRegistry` mapea tipos de cultivos a sus handlers, eliminando cascadas de `instanceof`:
```java
Map<Class<? extends Cultivo>, Function<Cultivo, Integer>> absorberAguaHandlers;
```

#### 4. Factory Method
`PlantacionService.crearCultivo()` usa switch expressions para crear instancias:
```java
private Cultivo crearCultivo(String especie) {
    return switch (especie) {
        case "Pino" -> new Pino("cedro");
        case "Olivo" -> new Olivo(TipoAceituna.NEGRA);
        case "Lechuga" -> new Lechuga("Mantecosa");
        case "Zanahoria" -> new Zanahoria(true);
        default -> null;
    };
}
```

#### 5. Strategy Pattern (implícito)
Cada servicio de cultivo implementa estrategias específicas de absorción de agua y visualización

#### 6. Template Method (implícito)
Clase abstracta `CultivoService` define métodos base que subclases especializan

#### 7. Generics con Bounded Type Parameters
```java
public <T extends Cultivo> Box<T> cosecharYempaquetar(Class<T> tipoCultivo)
```

---

## Estructura del Proyecto

### Organización de Paquetes

```
fORESTACION/
├── src/
│   ├── Main.java                         # Punto de entrada del sistema
│   │
│   ├── entidades/                        # CAPA DE DATOS (POJOs)
│   │   ├── cultivos/                     # Jerarquía de cultivos
│   │   │   ├── Cultivo.java              # Interface base
│   │   │   ├── Arbol.java                # Clase abstracta
│   │   │   │   ├── Pino.java             # Árbol concreto (variedad)
│   │   │   │   └── Olivo.java            # Árbol concreto (TipoAceituna)
│   │   │   ├── Hortaliza.java            # Clase abstracta
│   │   │   │   ├── Lechuga.java          # Hortaliza concreta (variedad)
│   │   │   │   └── Zanahoria.java        # Hortaliza concreta (isBabyCarrot)
│   │   │   └── TipoAceituna.java         # Enum (NEGRA, VERDE, MIXTA)
│   │   │
│   │   ├── terrenos/                     # Gestión de tierras
│   │   │   ├── Tierra.java               # Parcela de tierra
│   │   │   ├── Plantacion.java           # Plantación en tierra
│   │   │   └── RegistroForestal.java     # Registro catastral
│   │   │
│   │   └── personal/                     # Gestión de personal
│   │       ├── Trabajador.java           # Entidad trabajador
│   │       ├── AptoMedico.java           # Certificación médica (clase independiente)
│   │       ├── Tarea.java                # Entidad tarea
│   │       └── Herramienta.java          # Entidad herramienta
│   │
│   ├── servicios/                        # CAPA DE LÓGICA DE NEGOCIO
│   │   ├── cultivos/                     # Servicios de cultivos
│   │   │   ├── CultivoService.java       # Servicio base abstracto
│   │   │   ├── ArbolService.java         # Servicio de árboles
│   │   │   ├── PinoService.java          # Lógica específica de Pino
│   │   │   ├── OlivoService.java         # Lógica específica de Olivo
│   │   │   ├── LechugaService.java       # Lógica específica de Lechuga
│   │   │   ├── ZanahoriaService.java     # Lógica específica de Zanahoria
│   │   │   └── CultivoServiceRegistry.java  # Registry Pattern
│   │   │
│   │   ├── terrenos/                     # Servicios de terrenos
│   │   │   ├── TierraService.java        # Lógica de tierras
│   │   │   ├── PlantacionService.java    # Lógica de plantación
│   │   │   └── RegistroForestalService.java  # Persistencia
│   │   │
│   │   ├── personal/                     # Servicios de personal
│   │   │   └── TrabajadorService.java    # Lógica de trabajadores
│   │   │
│   │   └── negocio/                      # Orquestación de negocio
│   │       ├── FincasService.java        # Servicios de alto nivel
│   │       └── Box.java                  # Contenedor genérico
│   │
│   ├── riego/                            # SISTEMA DE RIEGO CONCURRENTE
│   │   ├── sensores/                     # Tareas de sensores
│   │   │   ├── TemperaturaReaderTask.java  # Lectura de temperatura
│   │   │   └── HumedadReaderTask.java      # Lectura de humedad
│   │   │
│   │   └── control/                      # Control de riego
│   │       └── ControlRiegoTask.java     # Orquestación de riego
│   │
│   └── excepciones/                      # GESTIÓN DE ERRORES
│       ├── ForestacionException.java     # Excepción base
│       ├── SuperficieInsuficienteException.java  # Error de superficie
│       ├── AguaAgotadaException.java     # Error de agua
│       ├── PersistenciaException.java    # Error de I/O
│       └── MensajesException.java        # Códigos y mensajes
│
├── out/                                  # Archivos compilados
│   └── production/
│       └── fORESTACION/
│
├── data/                                 # Datos persistidos
│   └── *.dat                             # Registros serializados
│
├── CLAUDE.md                             # Guía de arquitectura
├── README.md                             # Este archivo
└── HISTORIAS_USUARIOS.md                 # Casos de uso detallados
```

### Estadísticas del Código

- **Total de archivos Java**: 37
- **Paquetes**: 9
- **Entidades**: 15 (incluyendo AptoMedico como clase independiente)
- **Servicios**: 13
- **Excepciones**: 5
- **Tareas concurrentes**: 3
- **Líneas de código**: ~2,500

---

## Modelo de Dominio

### Jerarquía de Cultivos

```
                        Cultivo (interface)
                             |
                ┌────────────┴────────────┐
                |                         |
            Arbol                    Hortaliza
          (abstract)                 (abstract)
         ┌─────┴─────┐           ┌─────┴─────┐
         |           |           |           |
       Pino       Olivo      Lechuga    Zanahoria
    (variedad)  (TipoAceituna) (variedad) (isBabyCarrot)
```

**Atributos comunes**:
- `superficie` (m²)
- `agua` (litros)

**Atributos de Arbol**:
- `id` (generado automáticamente con AtomicLong)
- `altura` (metros)

**Atributos de Hortaliza**:
- `requiereInvernadero` (boolean)

### Características de Cultivos Específicos

| Cultivo    | Superficie | Agua Inicial | Característica Única         |
|------------|------------|--------------|------------------------------|
| Pino       | 2.0 m²     | 2 L          | `variedad` (String)          |
| Olivo      | 3.0 m²     | 5 L          | `fruto` (TipoAceituna enum)  |
| Lechuga    | 0.10 m²    | 1 L          | `variedad` (String)          |
| Zanahoria  | 0.15 m²    | 0 L          | `isBabyCarrot` (boolean)     |

### Refactorización Importante: AptoMedico

**AptoMedico** ahora es una **clase independiente** (no clase interna):

```java
// ANTES (clase interna en Trabajador)
public class Trabajador {
    public static class AptoMedico { ... }
}

// DESPUÉS (clase independiente)
package entidades.personal;
public class AptoMedico implements Serializable {
    private boolean apto;
    private LocalDate fechaEmision;
    private String observaciones;

    public boolean estaApto() { return apto; }
    public String getResumen() { ... }
}
```

**Beneficios de la refactorización**:
- ✅ Mayor cohesión y separación de responsabilidades
- ✅ Reutilizable en otros contextos
- ✅ Simplifica testing unitario
- ✅ Mejor serialización

### Relaciones del Modelo

```
RegistroForestal
    ├── id_padron: Long
    ├── propietario: String
    ├── avaluo: Double
    ├── tierra: Tierra ────────┐
    └── plantacion: Plantacion ┼──> Tierra
                              │      ├── id: Long
                              │      ├── superficie: Double
                              │      ├── domicilio: String
                              │      └── finca: Plantacion
                              │
                              └──> Plantacion
                                      ├── id: Long
                                      ├── nombre: String
                                      ├── agua_disponible: Integer
                                      ├── situada_en: Tierra
                                      ├── cultivos: List<Cultivo>
                                      └── trabajadores: List<Trabajador>
                                                              |
                                                Trabajador ───┘
                                                  ├── dni: Long
                                                  ├── nombre: String
                                                  ├── aptoMedico: AptoMedico
                                                  └── tareas: List<Tarea>
```

### Flujo de Dependencias entre Servicios

```
Main.java
  │
  ├─> Inicializa servicios individuales
  │   ├─> PinoService
  │   ├─> OlivoService
  │   ├─> LechugaService
  │   └─> ZanahoriaService
  │
  ├─> Crea CultivoServiceRegistry (inyecta servicios de cultivos)
  │
  ├─> Crea servicios de dominio
  │   ├─> PlantacionService (inyecta CultivoServiceRegistry)
  │   ├─> RegistroForestalService (inyecta CultivoServiceRegistry)
  │   ├─> FincasService (inyecta PlantacionService + CultivoServiceRegistry)
  │   └─> TrabajadorService
  │
  └─> Crea tareas de riego
      └─> ControlRiegoTask (inyecta PlantacionService)
```

---

## Instalación y Configuración

### Requisitos Previos

- **Java JDK**: 17 o superior
- **IDE recomendado**: IntelliJ IDEA (proyecto configurado para IntelliJ)
- **Sistema Operativo**: Windows, Linux, macOS

### Pasos de Instalación

#### 1. Clonar o Descargar el Proyecto

```bash
git clone <url-del-repositorio>
cd fORESTACION
```

#### 2. Compilar el Proyecto

Desde la raíz del proyecto:

```bash
javac -d out/production/fORESTACION -sourcepath src src/Main.java
```

Este comando:
- Compila `Main.java` y todas sus dependencias
- Genera archivos `.class` en `out/production/fORESTACION/`

#### 3. Ejecutar la Aplicación

```bash
java -cp out/production/fORESTACION Main
```

### Configuración en IntelliJ IDEA

1. **Abrir el proyecto**:
   - File → Open → Seleccionar carpeta `fORESTACION`

2. **Configurar JDK**:
   - File → Project Structure → Project
   - Seleccionar JDK 17+

3. **Ejecutar**:
   - Click derecho en `Main.java` → Run 'Main.main()'

### Verificación de la Instalación

Si la instalación es exitosa, verás la salida:

```
==============================================
EJEMPLO: PATRÓN ENTITY-SERVICE
==============================================

1. Creando tierra con plantación...
2. Creando registro forestal...
3. Plantando cultivos...
Se plantó un/a: Pino
Se plantó un/a: Olivo
...
```

---

## Guía de Uso

### Ejemplo Completo: Flujo de Trabajo

El archivo `Main.java` demuestra un flujo completo de uso del sistema:

#### 1. Inicializar Servicios (Dependency Injection)

```java
// Crear servicios de cultivos individuales
PinoService pinoService = new PinoService();
OlivoService olivoService = new OlivoService();
LechugaService lechugaService = new LechugaService();
ZanahoriaService zanahoriaService = new ZanahoriaService();

// Crear el Registry Pattern
CultivoServiceRegistry cultivoServiceRegistry = new CultivoServiceRegistry(
        pinoService, olivoService, lechugaService, zanahoriaService);

// Inyectar dependencias en servicios
PlantacionService plantacionService = new PlantacionService(cultivoServiceRegistry);
RegistroForestalService registroService = new RegistroForestalService(cultivoServiceRegistry);
FincasService fincasService = new FincasService(plantacionService, cultivoServiceRegistry);
```

#### 2. Crear Tierra y Plantación

```java
TierraService tierraService = new TierraService();
Tierra terreno = tierraService.crearTierraConPlantacion(
        1L,                      // ID catastral
        10000.0,                 // Superficie en m²
        "Agrelo, Mendoza",       // Domicilio
        "Finca del Madero"       // Nombre de plantación
);
Plantacion plantacion = terreno.getFinca();
```

#### 3. Crear Registro Forestal

```java
RegistroForestal registro = new RegistroForestal(
        1L,                      // Padrón
        terreno,                 // Tierra
        plantacion,              // Plantación
        "Juan Perez",            // Propietario
        50309233.55              // Avalúo
);
```

#### 4. Plantar Cultivos

```java
// Validación automática de superficie disponible
plantacionService.plantar(plantacion, "Pino", 5);
plantacionService.plantar(plantacion, "Olivo", 5);
plantacionService.plantar(plantacion, "Lechuga", 5);
plantacionService.plantar(plantacion, "Zanahoria", 5);

// Si no hay espacio suficiente, lanza SuperficieInsuficienteException
```

#### 5. Activar Sistema de Riego Automatizado

```java
// Crear tareas de sensores
TemperaturaReaderTask tareaTemp = new TemperaturaReaderTask();
HumedadReaderTask tareaHum = new HumedadReaderTask();
ControlRiegoTask tareaControl = new ControlRiegoTask(
        tareaTemp, tareaHum, plantacion, plantacionService);

// Ejecutar concurrentemente con 3 threads
ExecutorService executor = Executors.newFixedThreadPool(3);
try {
    executor.submit(tareaTemp);
    executor.submit(tareaHum);
    executor.submit(tareaControl);

    // Dejar correr el sistema por 20 segundos
    Thread.sleep(20000);

    // Detener tareas gracefully
    tareaTemp.detener();
    tareaHum.detener();
    tareaControl.detener();
} finally {
    executor.shutdownNow();  // Asegurar limpieza de recursos
}
```

**Lógica de riego**:
- Si `temperatura` está entre 8°C y 15°C
- Y `humedad` < 50%
- Entonces ejecutar `plantacionService.regar(plantacion)`
- Si agua disponible < 10L → lanza `AguaAgotadaException` y detiene riego

#### 6. Gestionar Trabajadores

```java
// Crear trabajadores con tareas
List<Tarea> tareas = new ArrayList<>();
tareas.add(new Tarea(1, LocalDate.now(), "Desmalezar"));
tareas.add(new Tarea(2, LocalDate.now(), "Abonar"));

Trabajador trabajador = new Trabajador(43888734L, "Juan Perez", tareas);
plantacion.getTrabajadoresInterno().add(trabajador);

// Asignar apto médico usando el servicio
TrabajadorService trabajadorService = new TrabajadorService();
trabajadorService.asignarAptoMedico(
        trabajador,
        true,
        LocalDate.now(),
        "Estado de salud: excelente"
);

// Ejecutar tareas con herramientas
trabajadorService.trabajar(
        trabajador,
        LocalDate.now(),
        new Herramienta(1L, "Pala", true)
);
```

#### 7. Fumigar Cultivos

```java
fincasService.addFinca(registro);
fincasService.fumigar(1L, "insecticida orgánico");
```

#### 8. Cosechar y Empaquetar (Tipo-Seguro)

```java
// Cosechar lechugas
Box<Lechuga> cajaLechugas = fincasService.cosecharYempaquetar(Lechuga.class);
cajaLechugas.mostrarContenidoCaja();

// Cosechar pinos
Box<Pino> cajaPinos = fincasService.cosecharYempaquetar(Pino.class);
cajaPinos.mostrarContenidoCaja();
```

Los cultivos cosechados se eliminan de la plantación automáticamente.

#### 9. Persistir Datos

```java
// Guardar registro en disco (data/Juan Perez.dat)
registroService.persistir(registro);

// Leer registro desde disco
RegistroForestal registro_leido = RegistroForestalService.leerRegistro("Juan Perez");
registroService.mostrarDatos(registro_leido);
```

### Manejo de Excepciones

```java
try {
    plantacionService.plantar(plantacion, "Pino", 1000);  // Muchos cultivos

} catch (SuperficieInsuficienteException e) {
    System.err.println(e.getFullMessage());
    System.err.println("Superficie requerida: " + e.getSuperficieRequerida() + " m²");
    System.err.println("Superficie disponible: " + e.getSuperficieDisponible() + " m²");

} catch (ForestacionException e) {
    System.err.println(e.getErrorCode() + " - " + e.getUserMessage());
}
```

---

## Documentación Técnica

### API de Servicios Principales

#### PlantacionService

```java
/**
 * Planta cultivos con validación de superficie
 * @throws SuperficieInsuficienteException si no hay espacio
 */
boolean plantar(Plantacion plantacion, String especie, int cantidad)

/**
 * Riega todos los cultivos
 * @throws AguaAgotadaException si agua < 10L
 */
boolean regar(Plantacion plantacion)

/**
 * Consume (elimina) cultivos de un tipo específico
 */
<T extends Cultivo> boolean consumir(Plantacion plantacion, Class<T> tipoCultivo)
```

#### FincasService

```java
/**
 * Fumiga cultivos de una finca
 */
void fumigar(Long id_finca, String insecticida)

/**
 * Activa sistema de riego automatizado
 */
void regar() throws InterruptedException

/**
 * Cosecha cultivos por tipo (tipo-seguro con generics)
 */
<T extends Cultivo> Box<T> cosecharYempaquetar(Class<T> tipoCultivo)
```

#### RegistroForestalService

```java
/**
 * Persiste registro en disco
 * @throws PersistenciaException si hay error de I/O
 */
void persistir(RegistroForestal registro)

/**
 * Lee registro desde disco
 * @throws PersistenciaException si hay error de I/O
 */
static RegistroForestal leerRegistro(String propietario)

/**
 * Muestra datos completos del registro
 */
void mostrarDatos(RegistroForestal registro)
```

#### TrabajadorService

```java
/**
 * Asigna apto médico al trabajador
 */
void asignarAptoMedico(Trabajador trabajador, boolean apto,
                      LocalDate fecha, String observaciones)

/**
 * Ejecuta trabajo con herramienta
 * @return true si ejecutó tareas, false si no está apto
 */
boolean trabajar(Trabajador trabajador, LocalDate fecha, Herramienta herramienta)
```

### Extensibilidad: Agregar Nuevo Cultivo

Para agregar un nuevo cultivo (ej. "Tomate"):

#### 1. Crear Entidad

```java
package entidades.cultivos;

public final class Tomate extends Hortaliza {
    private final String variedad;

    public Tomate(String variedad) {
        super(1, 0.20, false);  // agua, superficie, invernadero
        this.variedad = variedad;
    }

    public String getVariedad() {
        return variedad;
    }
}
```

#### 2. Crear Servicio

```java
package servicios.cultivos;

public class TomateService extends CultivoService {
    @Override
    public int absorverAgua(Tomate tomate) {
        int aguaAbsorbida = 2;
        tomate.setAgua(tomate.getAgua() + aguaAbsorbida);
        return aguaAbsorbida;
    }

    @Override
    public void mostrarDatos(Tomate tomate) {
        System.out.println("Tomate - Variedad: " + tomate.getVariedad());
    }
}
```

#### 3. Registrar en CultivoServiceRegistry

```java
public CultivoServiceRegistry(..., TomateService tomateService) {
    // ...
    absorberAguaHandlers.put(Tomate.class, c -> tomateService.absorverAgua((Tomate) c));
    mostrarDatosHandlers.put(Tomate.class, c -> tomateService.mostrarDatos((Tomate) c));
}
```

#### 4. Actualizar Factory en PlantacionService

```java
private Cultivo crearCultivo(String especie) {
    return switch (especie) {
        case "Pino" -> new Pino("cedro");
        case "Olivo" -> new Olivo(TipoAceituna.NEGRA);
        case "Tomate" -> new Tomate("Cherry");  // <-- NUEVO
        case "Lechuga" -> new Lechuga("Mantecosa");
        case "Zanahoria" -> new Zanahoria(true);
        default -> null;
    };
}
```

#### 5. Instanciar en Main.java

```java
TomateService tomateService = new TomateService();
CultivoServiceRegistry registry = new CultivoServiceRegistry(
        pinoService, olivoService, lechugaService, zanahoriaService, tomateService);
```

**Resultado**: El sistema ahora soporta tomates sin modificar código existente (Open/Closed Principle).

---

## Códigos de Error

### Jerarquía de Excepciones

| Código   | Excepción                          | Descripción                                    |
|----------|-----------------------------------|------------------------------------------------|
| ERROR 00 | `ForestacionException`            | Excepción base del sistema                     |
| ERROR 01 | `AguaAgotadaException`            | Agua disponible insuficiente (< 10L)           |
| ERROR 02 | `SuperficieInsuficienteException` | No hay espacio para plantar                    |
| ERROR 03 | `PersistenciaException`           | Archivo no encontrado (escritura)              |
| ERROR 04 | `PersistenciaException`           | Error de I/O (escritura)                       |
| ERROR 05 | `PersistenciaException`           | Archivo no encontrado (lectura)                |
| ERROR 06 | `PersistenciaException`           | Error de I/O (lectura)                         |
| ERROR 07 | `PersistenciaException`           | Clase no encontrada (deserialización)          |

### Ejemplo de Mensaje de Error

```
ERROR 02 - Superficie insuficiente para plantar
No hay suficiente superficie disponible para plantar Pino.
Superficie requerida: 2.00 m²
Superficie disponible: 1.50 m²
```

---

## Mejores Prácticas del Proyecto

### 1. Inicialización de Servicios

Siempre seguir el orden de inicialización por dependencias:

```java
// 1. Servicios individuales sin dependencias
PinoService pinoService = new PinoService();

// 2. Servicios que dependen de otros
CultivoServiceRegistry registry = new CultivoServiceRegistry(pinoService, ...);

// 3. Servicios de alto nivel
PlantacionService plantacionService = new PlantacionService(registry);
```

### 2. Manejo de Excepciones

Orden de catch blocks (específico → general):

```java
try {
    // operaciones
} catch (SuperficieInsuficienteException e) {
    // manejo específico
} catch (AguaAgotadaException e) {
    // manejo específico
} catch (PersistenciaException e) {
    // manejo específico
} catch (ForestacionException e) {
    // manejo general de excepciones de negocio
} catch (Exception e) {
    // manejo de errores inesperados
}
```

### 3. Gestión de Recursos

Siempre usar try-finally para recursos:

```java
ExecutorService executor = Executors.newFixedThreadPool(3);
try {
    // trabajo concurrente
} finally {
    executor.shutdownNow();  // Garantiza limpieza
}
```

### 4. Acceso a Colecciones

Usar métodos `getXxxInterno()` solo en servicios:

```java
// En servicios (acceso mutable)
plantacion.getCultivosInterno().add(cultivo);

// En código cliente (vista inmutable)
List<Cultivo> cultivos = plantacion.getCultivos();  // Unmodifiable
```

---

## Compilación y Empaquetado

### Compilar Todo el Proyecto

```bash
# Desde la raíz del proyecto
javac -d out/production/fORESTACION -sourcepath src src/Main.java
```

### Crear JAR Ejecutable

```bash
# Compilar
javac -d out/production/fORESTACION -sourcepath src src/Main.java

# Crear JAR
cd out/production/fORESTACION
jar cfe ../../../forestacion.jar Main .

# Ejecutar JAR
cd ../../..
java -jar forestacion.jar
```

---

## Contribución

### Cómo Contribuir

1. Fork el repositorio
2. Crear una rama para tu feature: `git checkout -b feature/nueva-funcionalidad`
3. Hacer commit de tus cambios: `git commit -m 'Agregar nueva funcionalidad'`
4. Push a la rama: `git push origin feature/nueva-funcionalidad`
5. Abrir un Pull Request

### Guías de Contribución

- Seguir el patrón **Entity-Service** estrictamente
- Escribir JavaDoc para todos los métodos públicos
- Implementar manejo de excepciones robusto
- Agregar tests unitarios (cuando aplique)
- Mantener la consistencia de nombres y estilos

---

## Licencia

Este proyecto es de código abierto y está disponible bajo la licencia MIT.

---

## Contacto y Soporte

- **Documentación adicional**: Ver `CLAUDE.md` para guías de arquitectura
- **Historias de usuario**: Ver `HISTORIAS_USUARIOS.md` para casos de uso detallados
- **Issues**: Reportar bugs y sugerencias en el repositorio

---

## Notas de Versión

### Versión 1.0.0 (Actual)

**Características**:
- Sistema completo de gestión forestal
- Soporte para 4 tipos de cultivos (Pino, Olivo, Lechuga, Zanahoria)
- Sistema de riego automatizado con 3 threads concurrentes
- Jerarquía completa de excepciones (ERROR 01-07)
- Persistencia con serialización
- Gestión de trabajadores y tareas
- **AptoMedico como clase independiente** (refactorizado)
- Patrón Entity-Service + Registry Pattern + Dependency Injection

**Arquitectura**:
- 37 archivos Java
- 9 paquetes organizados
- ~2,500 líneas de código
- Patrón Entity-Service estricto

---

## Agradecimientos

Este proyecto fue desarrollado como demostración de arquitectura empresarial en Java, implementando patrones de diseño profesionales y mejores prácticas de desarrollo.

---

**fORESTACION** - Sistema de Gestión Forestal | Desarrollado con Java 17+ | © 2025
