# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

This is a Java application for managing forestry operations (fORESTACION), including plantations, crops, irrigation systems, and workers. The application demonstrates an Entity-Service architectural pattern with concurrent irrigation control.

## Build & Run Commands

This is an IntelliJ IDEA project without Maven/Gradle:

```bash
# Compile the project (from project root)
javac -d out/production/fORESTACION -sourcepath src src/Main.java

# Run the application
java -cp out/production/fORESTACION Main
```

The main entry point is `src/Main.java`.

**Important:** When compiling, ensure all packages are accessible. If you encounter issues, you may need to compile specific packages first or use wildcards like `src/**/*.java` (though this syntax varies by shell).

## Architecture & Design Patterns

### Entity-Service Pattern

The codebase strictly separates **entities** (data/state) from **services** (business logic):

- **Entities** (`entidades/`): POJOs containing only state and getters/setters. No business logic.
- **Services** (`servicios/`): All business logic, validations, and operations on entities.

Example:
- `Plantacion` (entity) holds plantation data
- `PlantacionService` contains methods like `plantar()`, `regar()`, `consumir()`

### Exception Hierarchy

The application uses a professional exception hierarchy for robust error handling:

**Base Exception:**
- `ForestacionException`: Base checked exception for all business exceptions
  - Contains `errorCode`, `userMessage`, and technical message
  - Provides `getFullMessage()` for formatted output

**Specific Business Exceptions** (all extend `ForestacionException`):
- `SuperficieInsuficienteException`: Thrown when insufficient land area for planting
  - Includes `tipoCultivo`, `superficieRequerida`, `superficieDisponible`
- `AguaAgotadaException`: Thrown when water level drops below minimum threshold (< 10L)
  - Includes `aguaDisponible`, `aguaMinima`
- `PersistenciaException`: Thrown during file I/O operations (read/write)
  - Uses factory methods: `fromIOException()`, `fromClassNotFoundException()`
  - Includes `TipoOperacion` enum (LECTURA/ESCRITURA)

**Error Messages:**
- Centralized in `MensajesException` utility class (prevents instantiation)
- Error codes: ERROR 00-07 with consistent formatting
- Provides both technical and user-friendly messages

### Package Structure

```
entidades/
├── cultivos/        # Crop entities (Cultivo interface, Arbol, Hortaliza hierarchies)
├── terrenos/        # Land entities (Tierra, Plantacion, RegistroForestal)
└── personal/        # Worker entities (Trabajador, Tarea, Herramienta)

servicios/
├── cultivos/        # Crop-specific services (PinoService, OlivoService, etc.)
├── terrenos/        # Land services (PlantacionService, TierraService, RegistroForestalService)
├── personal/        # Worker services (TrabajadorService)
└── negocio/         # Business orchestration (FincasService, Box<T>)

riego/
├── sensores/        # Sensor reader tasks (TemperaturaReaderTask, HumedadReaderTask)
└── control/         # Irrigation control (ControlRiegoTask)

excepciones/         # Custom exceptions (SuperficieInsuficienteException)
```

### Key Architectural Concepts

1. **Dependency Injection**: All services receive their dependencies via constructor injection rather than creating them internally. This promotes testability and loose coupling.
   - Example: `PlantacionService` receives `CultivoServiceRegistry` in constructor
   - Example: `ControlRiegoTask` receives `PlantacionService` as dependency
   - Main class (`Main.java:39-57`) demonstrates proper DI setup

2. **Registry Pattern**: `CultivoServiceRegistry` eliminates instanceof cascades by mapping crop classes to their service handlers using `Map<Class<? extends Cultivo>, Function<>>`.
   - Benefits: Follows Open/Closed Principle, adding new crops doesn't require modifying existing code
   - Provides two operations: `absorberAgua()` and `mostrarDatos()`
   - Throws `IllegalArgumentException` if crop type is not registered
   - See `CultivoServiceRegistry.java:18-83` for implementation

3. **Service Delegation**: Services delegate to other services through the registry pattern. Example: `PlantacionService.absorberAguaCultivo()` (line 128) delegates to `CultivoServiceRegistry.absorberAgua()` instead of using instanceof checks.

4. **Exception Handling**: Professional exception hierarchy with checked exceptions for business logic errors:
   - All services throw `ForestacionException` or its subclasses
   - Exceptions include error codes, technical messages, and user-friendly messages
   - Main class demonstrates proper multi-catch blocks with specific-to-general ordering
   - Resources (streams) are properly closed in finally blocks

5. **Concurrency**: The irrigation system uses Java's `ExecutorService` with 3 concurrent tasks:
   - `TemperaturaReaderTask`: Reads temperature sensors
   - `HumedadReaderTask`: Reads humidity sensors
   - `ControlRiegoTask`: Orchestrates irrigation based on sensor data (temp 8-15°C, humidity < 50%)
   - `ControlRiegoTask` catches `AguaAgotadaException` and stops irrigation automatically
   - All tasks have `volatile boolean ejecutando` flags for graceful shutdown

6. **Type-Safe Generics**: `Box<T extends Cultivo>` is a generic container for harvested crops. `FincasService.cosecharYempaquetar()` uses bounded type parameters (`<T extends Cultivo>`) and `Class<T>` for compile-time type safety.

7. **Serialization**: `RegistroForestal` and all entities implement `Serializable` for persistence to disk (see `RegistroForestalService.persistir()` and `leerRegistro()`).

8. **Factory Pattern**: `PlantacionService.crearCultivo()` (line 85) is a private factory method using Java switch expressions to create crop instances based on species name.

## Domain Model

### Crop Hierarchy

```
Cultivo (interface)
├── Arbol (abstract)
│   ├── Pino (madera: String)
│   └── Olivo (tipo_aceituna: TipoAceituna enum)
└── Hortaliza (abstract)
    ├── Lechuga (variedad: String)
    └── Zanahoria (organico: boolean)
```

All crops have `superficie` (m²) and `agua` (L) properties. Crop-specific services handle water absorption logic.

### Service Initialization Pattern

Services must be initialized in the correct order due to dependency injection (see `Main.java:39-57`):

1. Create individual crop services (`PinoService`, `OlivoService`, etc.)
2. Create `CultivoServiceRegistry` and inject crop services
3. Create other services and inject their dependencies:
   - `PlantacionService` needs `CultivoServiceRegistry`
   - `RegistroForestalService` needs `CultivoServiceRegistry`
   - `FincasService` needs both `PlantacionService` and `CultivoServiceRegistry`

**Anti-pattern:** Do not instantiate services inside other services (breaks DI principle).

### Business Flow

1. Create `Tierra` (land) with `Plantacion` (plantation) via `TierraService`
2. Create `RegistroForestal` (cadastral registry) linking land, plantation, and owner
3. Plant crops using `PlantacionService.plantar()` - validates available surface area
4. Start automated irrigation with concurrent sensor tasks + control task
5. Manage workers (`Trabajador`) with tasks (`Tarea`) and medical clearance
6. Harvest crops by type using `FincasService.cosecharYempaquetar()` - returns type-safe `Box<T>`
7. Persist registry to disk via `RegistroForestalService.persistir()`

## Important Implementation Notes

### Exception Handling Best Practices

**Throwing Exceptions:**
- Services throw checked `ForestacionException` subclasses for business errors
- Use specific exception constructors with detailed information (e.g., superficies, agua levels)
- Include both technical and user-friendly messages
- Chain exceptions properly using cause parameter

**Catching Exceptions:**
- Order catch blocks from most specific to most general
- Catch `ForestacionException` subclasses before generic `Exception`
- Use `System.err.println()` for error output
- Display formatted details using exception getters (`getSuperficieRequerida()`, etc.)
- Always restore interrupt status: `Thread.currentThread().interrupt()`

**Resource Management:**
- Use try-finally blocks for stream resources
- Close streams in finally block even if exception occurs
- Catch and log secondary exceptions during resource cleanup

### Water Management

- Plantation has `agua_disponible` (available water in liters)
- Each crop absorbs water during irrigation via its service's `absorverAgua()` method
- If water drops below 10L, throws `AguaAgotadaException` with detailed water levels
- `ControlRiegoTask` catches this exception and stops irrigation automatically

### Surface Area Validation

- `PlantacionService.plantar()` validates available surface before planting
- Throws `SuperficieInsuficienteException` with surface details if insufficient space
- Throws `IllegalArgumentException` if crop species is not recognized

### Persistence

- Configurable path: `data/{propietario}.dat` (relative to project root)
- Creates `data/` directory automatically if it doesn't exist
- Uses Java Object Serialization with try-finally for resource safety
- Throws `PersistenciaException` with specific error codes (ERROR 03-07)
- Factory methods distinguish between FileNotFoundException, IOException, ClassNotFoundException

### Concurrency Control

- Always use `ExecutorService.shutdownNow()` in finally block to ensure cleanup
- Sensor tasks have `volatile boolean ejecutando` flag for graceful shutdown via `detener()`
- Control task checks sensors every 2.5 seconds (2500ms sleep)
- Control task handles `AguaAgotadaException` to stop irrigation when water is depleted

## Working with This Codebase

### Adding New Crop Types

1. Create entity class extending `Arbol` or `Hortaliza` in `entidades/cultivos/`
2. Create corresponding service extending `ArbolService` or `CultivoService` in `servicios/cultivos/`
3. Register the new service in `CultivoServiceRegistry` constructor:
   - Add service field and constructor parameter
   - Register handlers in `absorberAguaHandlers` map
   - Register handlers in `mostrarDatosHandlers` map
4. Update factory in `PlantacionService.crearCultivo()` to add new case to switch expression
5. Update `Main.java` to instantiate the new service and pass it to `CultivoServiceRegistry`

### Adding New Business Exceptions

1. Extend `ForestacionException` in `excepciones/` package
2. Define specific fields for exception context (e.g., `aguaDisponible`)
3. Create constructors calling super with error code from `MensajesException`
4. Add error code constant and message methods to `MensajesException`
5. Update service methods to throw the new exception
6. Add catch block in `Main.java` following specific-to-general order

### Modifying Services

- Keep entities as pure data containers (no business logic)
- All validation, calculation, and business rules belong in services
- Follow the delegation pattern for polymorphic operations
- Throw specific checked exceptions for business rule violations
- Use try-finally for resource management (files, streams)
- Document exception conditions in JavaDoc `@throws` tags
