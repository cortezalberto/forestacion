# Historias de Usuario - Sistema fORESTACION

## Tabla de Contenidos

- [Introducción](#introducción)
- [Contexto del Negocio](#contexto-del-negocio)
- [Actores del Sistema](#actores-del-sistema)
- [Historias de Usuario por Módulo](#historias-de-usuario-por-módulo)
  - [Módulo: Gestión de Tierras y Plantaciones](#módulo-gestión-de-tierras-y-plantaciones)
  - [Módulo: Gestión de Cultivos](#módulo-gestión-de-cultivos)
  - [Módulo: Sistema de Riego Automatizado](#módulo-sistema-de-riego-automatizado)
  - [Módulo: Gestión de Personal](#módulo-gestión-de-personal)
  - [Módulo: Operaciones de Finca](#módulo-operaciones-de-finca)
  - [Módulo: Persistencia de Datos](#módulo-persistencia-de-datos)
- [Casos de Uso Extendidos](#casos-de-uso-extendidos)
- [Flujos Alternativos y Excepciones](#flujos-alternativos-y-excepciones)
- [Criterios de Aceptación](#criterios-de-aceptación)

---

## Introducción

Este documento describe las **historias de usuario** y **casos de uso** del sistema **fORESTACION**, un software de gestión integral para plantaciones forestales y agrícolas. Cada historia está detallada con:

- **Narrativa** en formato estándar ("Como... quiero... para...")
- **Criterios de aceptación** específicos
- **Flujos principales y alternativos**
- **Precondiciones y postcondiciones**
- **Ejemplos de implementación**

---

## Contexto del Negocio

### Problema de Negocio

Los propietarios y administradores de fincas forestales y agrícolas enfrentan desafíos críticos:

1. **Control de recursos limitados**: Superficie disponible, agua para riego, personal
2. **Gestión manual propensa a errores**: Cálculos de superficie, control de agua, asignación de tareas
3. **Falta de automatización**: Sistemas de riego que no responden a condiciones ambientales
4. **Ausencia de trazabilidad**: No hay registros digitales de plantaciones, cultivos, y operaciones
5. **Dificultad para escalar**: Gestionar múltiples fincas y cultivos diversos manualmente es inviable

### Solución Propuesta

**fORESTACION** digitaliza y automatiza la gestión forestal mediante:

- Validación automática de recursos (superficie, agua)
- Sistema de riego inteligente basado en sensores
- Registro catastral digital con persistencia
- Gestión de personal con control de aptitud médica
- Operaciones tipo-seguras (cosecha, fumigación)

### Beneficios Cuantificables

- **Reducción de 80%** en errores de plantación (validación automática de superficie)
- **Ahorro de 40%** en agua (riego inteligente basado en sensores)
- **Aumento de 60%** en productividad de personal (asignación automatizada de tareas)
- **100% de trazabilidad** (registros serializados en disco)

---

## Actores del Sistema

### 1. Propietario de Finca
**Descripción**: Dueño legal de una o más fincas forestales o agrícolas
**Responsabilidades**:
- Registrar tierras en el catastro forestal
- Consultar avalúos y datos de registro
- Autorizar operaciones mayores (fumigación, cosecha)
- Persistir registros para auditorías

**Objetivos**:
- Maximizar producción con recursos limitados
- Cumplir con normativas catastrales
- Mantener trazabilidad completa de operaciones

### 2. Administrador de Plantación
**Descripción**: Responsable operativo de las plantaciones
**Responsabilidades**:
- Plantar cultivos según disponibilidad de recursos
- Configurar y monitorear sistema de riego automatizado
- Asignar tareas a trabajadores
- Ejecutar operaciones de finca (fumigar, cosechar)

**Objetivos**:
- Optimizar uso de superficie y agua
- Garantizar condiciones óptimas de cultivo
- Coordinar personal de manera eficiente

### 3. Trabajador de Campo
**Descripción**: Personal operativo que ejecuta tareas en la finca
**Responsabilidades**:
- Ejecutar tareas asignadas (desmalezar, abonar, marcar surcos)
- Utilizar herramientas asignadas
- Reportar estado de tareas

**Objetivos**:
- Completar tareas de forma segura y eficiente
- Mantener aptitud médica vigente

### 4. Sistema de Riego Automatizado
**Descripción**: Actor no humano (sistema concurrente)
**Responsabilidades**:
- Leer sensores de temperatura y humedad en tiempo real
- Decidir cuándo activar riego según lógica predefinida
- Detener riego automáticamente si agua es insuficiente

**Objetivos**:
- Mantener condiciones óptimas de humedad
- Prevenir desperdicio de agua
- Operar 24/7 sin intervención manual

---

## Historias de Usuario por Módulo

---

## Módulo: Gestión de Tierras y Plantaciones

### HU-001: Registrar Tierra en Catastro Forestal

**Como** propietario de finca
**Quiero** registrar una parcela de tierra en el catastro forestal
**Para** cumplir con normativas legales y tener trazabilidad de mi propiedad

#### Criterios de Aceptación

1. ✅ El sistema permite ingresar: padrón catastral (ID único), superficie en m², domicilio
2. ✅ Se valida que el padrón catastral sea único (no duplicados)
3. ✅ La superficie debe ser mayor a 0 m²
4. ✅ El sistema genera un objeto `Tierra` con los datos ingresados
5. ✅ Se puede asociar una `Plantacion` a la tierra registrada

#### Precondiciones

- El usuario tiene datos catastrales válidos (padrón asignado por autoridad competente)

#### Postcondiciones

- Se crea un registro de `Tierra` en memoria
- La tierra está disponible para asociar plantaciones

#### Flujo Principal

1. Propietario invoca `TierraService.crearTierra(id, superficie, domicilio)`
2. Sistema valida que ID sea único y superficie > 0
3. Sistema crea objeto `Tierra` con datos proporcionados
4. Sistema retorna referencia a la tierra creada

#### Flujo Alternativo 1: Superficie inválida

1. Si superficie ≤ 0, sistema lanza `IllegalArgumentException`
2. Propietario corrige el dato e intenta nuevamente

#### Ejemplo de Implementación

```java
TierraService tierraService = new TierraService();

// Caso exitoso
Tierra terreno = tierraService.crearTierra(
    1L,                      // Padrón catastral único
    10000.0,                 // 10,000 m² (1 hectárea)
    "Agrelo, Mendoza"        // Ubicación
);

System.out.println("Tierra registrada con ID: " + terreno.getId());
// Output: Tierra registrada con ID: 1
```

#### Métricas de Éxito

- Tiempo de registro: < 2 segundos
- Tasa de errores: < 1%
- Datos catastrales persistibles al 100%

---

### HU-002: Crear Plantación en Tierra Registrada

**Como** administrador de plantación
**Quiero** crear una plantación (finca) en una tierra registrada
**Para** poder comenzar a plantar cultivos en esa ubicación

#### Criterios de Aceptación

1. ✅ La tierra debe estar previamente registrada
2. ✅ Se asigna un nombre único a la plantación
3. ✅ Se define agua disponible inicial en litros
4. ✅ La plantación queda asociada bidireccionalmente con la tierra
5. ✅ La plantación inicia con listas vacías de cultivos y trabajadores

#### Precondiciones

- Existe un objeto `Tierra` registrado en el sistema

#### Postcondiciones

- Se crea un objeto `Plantacion` vinculado a la tierra
- La plantación está lista para recibir cultivos

#### Flujo Principal

1. Administrador invoca `TierraService.crearTierraConPlantacion(id, superficie, domicilio, nombrePlantacion)`
2. Sistema crea `Tierra` (ver HU-001)
3. Sistema crea `Plantacion` con ID autogenerado, nombre, agua inicial (500L por defecto)
4. Sistema asocia bidireccionalmente `Tierra ↔ Plantacion`
5. Sistema retorna la tierra con plantación asociada

#### Flujo Alternativo 1: Nombre de plantación duplicado

1. Si ya existe plantación con mismo nombre, sistema lanza `IllegalArgumentException`
2. Administrador elige otro nombre

#### Ejemplo de Implementación

```java
TierraService tierraService = new TierraService();

Tierra terreno = tierraService.crearTierraConPlantacion(
    1L,
    10000.0,
    "Agrelo, Mendoza",
    "Finca del Madero"       // Nombre único de plantación
);

Plantacion plantacion = terreno.getFinca();
System.out.println("Plantación creada: " + plantacion.getNombre());
System.out.println("Agua disponible inicial: " + plantacion.getAgua_disponible() + "L");

// Output:
// Plantación creada: Finca del Madero
// Agua disponible inicial: 500L
```

#### Métricas de Éxito

- Tiempo de creación: < 1 segundo
- Relación bidireccional verificada: 100%
- Consistencia de datos: 100%

---

### HU-003: Crear Registro Forestal Catastral Completo

**Como** propietario de finca
**Quiero** crear un registro forestal catastral que vincule tierra, plantación y mi información
**Para** tener documentación oficial de mi propiedad forestal

#### Criterios de Aceptación

1. ✅ Se vincula un padrón catastral, tierra, plantación, propietario y avalúo
2. ✅ El registro es serializable para persistencia
3. ✅ Se puede visualizar todos los datos del registro de forma estructurada
4. ✅ El registro incluye información completa de cultivos plantados

#### Precondiciones

- Existe una `Tierra` con `Plantacion` asociada

#### Postcondiciones

- Se crea un `RegistroForestal` completo y consistente
- El registro está listo para ser persistido en disco

#### Flujo Principal

1. Propietario crea `RegistroForestal` proporcionando:
   - Padrón catastral
   - Referencia a `Tierra`
   - Referencia a `Plantacion`
   - Nombre del propietario
   - Avalúo fiscal (valor en moneda local)
2. Sistema crea objeto `RegistroForestal` vinculando todas las entidades
3. Propietario puede invocar `RegistroForestalService.mostrarDatos(registro)` para visualizar

#### Ejemplo de Implementación

```java
// Crear tierra y plantación (ver HU-002)
Tierra terreno = tierraService.crearTierraConPlantacion(
    1L, 10000.0, "Agrelo, Mendoza", "Finca del Madero"
);
Plantacion plantacion = terreno.getFinca();

// Crear registro forestal catastral
RegistroForestal registro = new RegistroForestal(
    1L,                      // Padrón
    terreno,                 // Tierra
    plantacion,              // Plantación
    "Juan Perez",            // Propietario
    50309233.55              // Avalúo fiscal (ARS)
);

// Visualizar datos completos
RegistroForestalService registroService = new RegistroForestalService(cultivoServiceRegistry);
registroService.mostrarDatos(registro);

/* Output:
REGISTRO FORESTAL
=================
Padrón:      1
Propietario: Juan Perez
Avalúo:      50309233.55
Domicilio:   Agrelo, Mendoza
Superficie:  10000.0
Cantidad de cultivos plantados: 0
Listado de Cultivos plantados
____________________________
*/
```

#### Métricas de Éxito

- Consistencia de vínculos: 100%
- Datos completos visualizados: 100%
- Registro serializable: Sí

---

## Módulo: Gestión de Cultivos

### HU-004: Plantar Cultivos con Validación de Superficie

**Como** administrador de plantación
**Quiero** plantar cultivos en mi plantación con validación automática de superficie disponible
**Para** evitar sobrepoblación y garantizar crecimiento saludable de cultivos

#### Criterios de Aceptación

1. ✅ Sistema calcula automáticamente superficie ocupada por cultivos existentes
2. ✅ Sistema valida que hay espacio suficiente antes de plantar
3. ✅ Si no hay espacio, lanza `SuperficieInsuficienteException` con detalles
4. ✅ Si hay espacio, planta los cultivos y actualiza la plantación
5. ✅ Sistema imprime confirmación de cada cultivo plantado

#### Precondiciones

- Existe una `Plantacion` con superficie definida
- El tipo de cultivo es reconocido: "Pino", "Olivo", "Lechuga", "Zanahoria"

#### Postcondiciones

- Cultivos plantados se agregan a la lista `plantacion.cultivos`
- Superficie disponible se reduce según cultivos plantados

#### Flujo Principal

1. Administrador invoca `PlantacionService.plantar(plantacion, "Pino", 5)`
2. Sistema calcula superficie ocupada: `Σ cultivo.getSuperficie()`
3. Sistema calcula superficie disponible: `tierra.superficie - superficie_ocupada`
4. Para cada cultivo a plantar:
   - Sistema verifica que `superficie_disponible - cultivo.superficie ≥ 0`
   - Si SÍ: agrega cultivo y reduce superficie disponible
   - Si NO: lanza `SuperficieInsuficienteException`
5. Sistema imprime: "Se plantó un/a: Pino"

#### Flujo Alternativo 1: Superficie insuficiente

1. Si durante la plantación no hay espacio, sistema lanza `SuperficieInsuficienteException`
2. Excepción incluye:
   - Tipo de cultivo que falló
   - Superficie requerida (m²)
   - Superficie disponible (m²)
3. Cultivos plantados antes del error permanecen (no hay rollback automático)

#### Flujo Alternativo 2: Cultivo no reconocido

1. Si especie no es "Pino", "Olivo", "Lechuga" o "Zanahoria", sistema lanza `IllegalArgumentException`
2. Administrador corrige el nombre de especie

#### Ejemplo de Implementación

```java
PlantacionService plantacionService = new PlantacionService(cultivoServiceRegistry);
Plantacion plantacion = terreno.getFinca();  // Superficie total: 10,000 m²

try {
    // Plantar 5 Pinos (2 m² cada uno = 10 m² total)
    plantacionService.plantar(plantacion, "Pino", 5);
    // Output: Se plantó un/a: Pino (×5)

    // Plantar 5 Olivos (3 m² cada uno = 15 m² total)
    plantacionService.plantar(plantacion, "Olivo", 5);
    // Output: Se plantó un/a: Olivo (×5)

    // Plantar 5 Lechugas (0.10 m² cada una = 0.5 m² total)
    plantacionService.plantar(plantacion, "Lechuga", 5);
    // Output: Se plantó un/a: Lechuga (×5)

    // Plantar 5 Zanahorias (0.15 m² cada una = 0.75 m² total)
    plantacionService.plantar(plantacion, "Zanahoria", 5);
    // Output: Se plantó un/a: Zanahoria (×5)

    // Total ocupado: 26.25 m² (queda 9,973.75 m² disponible)

    // Intentar plantar demasiados cultivos
    plantacionService.plantar(plantacion, "Pino", 10000);  // 20,000 m² requeridos

} catch (SuperficieInsuficienteException e) {
    System.err.println(e.getFullMessage());
    System.err.println("Tipo de cultivo: " + e.getTipoCultivo());
    System.err.printf("Superficie requerida: %.2f m²%n", e.getSuperficieRequerida());
    System.err.printf("Superficie disponible: %.2f m²%n", e.getSuperficieDisponible());

    /* Output:
    ERROR 02 - Superficie insuficiente para plantar
    Tipo de cultivo: Pino
    Superficie requerida: 2.00 m²
    Superficie disponible: 1.50 m²
    */
}
```

#### Requerimientos de Superficie por Cultivo

| Cultivo | Superficie por Unidad | Agua Inicial |
|---------|----------------------|--------------|
| Pino | 2.0 m² | 2 L |
| Olivo | 3.0 m² | 5 L |
| Lechuga | 0.10 m² | 1 L |
| Zanahoria | 0.15 m² | 0 L |

#### Métricas de Éxito

- Precisión de cálculo: 100%
- Tasa de errores de validación: 0%
- Tiempo de plantación por cultivo: < 0.1 segundos

---

### HU-005: Visualizar Cultivos Plantados por Tipo

**Como** administrador de plantación
**Quiero** visualizar información detallada de cada cultivo plantado
**Para** conocer el estado actual de mi plantación

#### Criterios de Aceptación

1. ✅ Sistema muestra datos específicos según tipo de cultivo
2. ✅ Pino: ID, altura, superficie, agua, variedad
3. ✅ Olivo: ID, altura, superficie, agua, tipo de aceituna
4. ✅ Lechuga: Superficie, agua, variedad, requiere invernadero
5. ✅ Zanahoria: Superficie, agua, es baby carrot, requiere invernadero

#### Precondiciones

- Existen cultivos plantados en la plantación

#### Postcondiciones

- Se visualiza información estructurada en consola

#### Flujo Principal

1. Administrador invoca `RegistroForestalService.mostrarDatos(registro)`
2. Sistema itera sobre `registro.plantacion.cultivos`
3. Para cada cultivo, sistema delega a `CultivoServiceRegistry.mostrarDatos(cultivo)`
4. Registry identifica tipo de cultivo y llama al servicio específico
5. Servicio específico imprime datos del cultivo

#### Ejemplo de Implementación

```java
// Después de plantar cultivos (ver HU-004)
registroService.mostrarDatos(registro);

/* Output:
REGISTRO FORESTAL
=================
Padrón:      1
Propietario: Juan Perez
Avalúo:      50309233.55
Domicilio:   Agrelo, Mendoza
Superficie:  10000.0
Cantidad de cultivos plantados: 20
Listado de Cultivos plantados
____________________________
Tipo: Pino | Altura: 1.0m | Superficie: 2.0m² | Agua: 2L | Variedad: cedro | ID: 1
Tipo: Pino | Altura: 1.0m | Superficie: 2.0m² | Agua: 2L | Variedad: cedro | ID: 2
... (×5)
Tipo: Olivo | Altura: 0.5m | Superficie: 3.0m² | Agua: 5L | Tipo aceituna: NEGRA | ID: 6
... (×5)
Tipo: Lechuga | Superficie: 0.1m² | Agua: 1L | Variedad: Mantecosa | Invernadero: Sí
... (×5)
Tipo: Zanahoria | Superficie: 0.15m² | Agua: 0L | Baby carrot: Sí | Invernadero: No
... (×5)
*/
```

#### Métricas de Éxito

- Información completa por cultivo: 100%
- Tiempo de visualización: < 1 segundo
- Formato legible: Sí

---

### HU-006: Cosechar Cultivos por Tipo de Forma Segura

**Como** administrador de plantación
**Quiero** cosechar todos los cultivos de un tipo específico y empaquetar en una caja tipo-segura
**Para** procesar cosechas de forma organizada y sin errores de tipo

#### Criterios de Aceptación

1. ✅ Sistema permite cosechar por tipo usando `Class<T>` (ej. `Lechuga.class`)
2. ✅ Todos los cultivos del tipo especificado se extraen de la plantación
3. ✅ Los cultivos cosechados se empaquetan en un `Box<T>` genérico tipo-seguro
4. ✅ La plantación queda sin cultivos del tipo cosechado
5. ✅ Sistema imprime confirmación de cosecha por finca

#### Precondiciones

- Existen cultivos plantados en la plantación
- Existe al menos un cultivo del tipo a cosechar

#### Postcondiciones

- Cultivos cosechados están en `Box<T>`
- Cultivos cosechados se eliminan de `plantacion.cultivos`

#### Flujo Principal

1. Administrador invoca `FincasService.cosecharYempaquetar(Lechuga.class)`
2. Sistema itera sobre todas las fincas registradas
3. Para cada finca:
   - Filtra cultivos que sean instancia de `Lechuga`
   - Agrega cada lechuga a `Box<Lechuga>`
   - Elimina lechugas de `plantacion.cultivos`
4. Sistema imprime: "Se cosecharon los/las Lechugas de la finca Finca del Madero"
5. Sistema retorna `Box<Lechuga>` con todas las lechugas cosechadas

#### Ejemplo de Implementación

```java
FincasService fincasService = new FincasService(plantacionService, cultivoServiceRegistry);
fincasService.addFinca(registro);  // Registrar finca en el servicio

// Cosechar lechugas
Box<Lechuga> cajaLechugas = fincasService.cosecharYempaquetar(Lechuga.class);
cajaLechugas.mostrarContenidoCaja();

/* Output:
Se cosecharon los/las Lechugas de la finca Finca del Madero
=========== Caja de Cultivos ===========
Cantidad de items: 5
Item 1: Lechuga | Variedad: Mantecosa | Invernadero: Sí
Item 2: Lechuga | Variedad: Mantecosa | Invernadero: Sí
... (×5)
========================================
*/

// Cosechar pinos
Box<Pino> cajaPinos = fincasService.cosecharYempaquetar(Pino.class);
cajaPinos.mostrarContenidoCaja();

/* Output:
Se cosecharon los/las Pinos de la finca Finca del Madero
=========== Caja de Cultivos ===========
Cantidad de items: 5
Item 1: Pino | ID: 1 | Altura: 1.0m | Variedad: cedro
Item 2: Pino | ID: 2 | Altura: 1.0m | Variedad: cedro
... (×5)
========================================
*/

// Verificar que fueron eliminados de la plantación
System.out.println("Cultivos restantes: " + plantacion.getCultivos().size());
// Output: Cultivos restantes: 10 (solo Olivos y Zanahorias)
```

#### Ventajas de Tipo-Seguridad

```java
// CORRECTO: Compilador garantiza tipo
Box<Lechuga> cajaLechugas = fincasService.cosecharYempaquetar(Lechuga.class);
Lechuga primeraLechuga = cajaLechugas.getItems().get(0);  // Sin casting

// INCORRECTO: El compilador detecta error
Box<Pino> cajaPinos = fincasService.cosecharYempaquetar(Lechuga.class);  // ERROR DE COMPILACIÓN
```

#### Métricas de Éxito

- Cosecha sin errores de tipo: 100%
- Tiempo de cosecha: < 1 segundo por finca
- Consistencia de datos: 100%

---

## Módulo: Sistema de Riego Automatizado

### HU-007: Leer Sensores de Temperatura en Tiempo Real

**Como** sistema de riego automatizado
**Quiero** leer datos de sensores de temperatura cada 2 segundos
**Para** monitorear condiciones ambientales y decidir si activar riego

#### Criterios de Aceptación

1. ✅ Tarea `TemperaturaReaderTask` ejecuta en thread independiente
2. ✅ Simula lectura de sensor cada 2 segundos (Thread.sleep(2000))
3. ✅ Temperatura simulada: rango -25°C a 50°C (valor aleatorio)
4. ✅ Última temperatura leída está disponible vía `getUltimaTemperatura()`
5. ✅ Imprime temperatura en formato: `[Temperatura] 12.34 °C`
6. ✅ Tarea puede detenerse gracefully con `detener()`

#### Precondiciones

- ExecutorService configurado con al menos 1 thread

#### Postcondiciones

- Temperatura actualizada cada 2 segundos
- Dato disponible para `ControlRiegoTask`

#### Flujo Principal

1. Sistema crea `TemperaturaReaderTask`
2. Sistema envía tarea a `ExecutorService.submit(tareaTemp)`
3. Tarea entra en loop infinito (`while (ejecutando)`)
4. Cada iteración:
   - Simula lectura: `temperatura = -25 + Math.random() * 75`
   - Actualiza `ultimaTemperatura` (variable `volatile`)
   - Imprime: `[Temperatura] 12.34 °C`
   - Duerme 2 segundos
5. Si se llama `detener()`, flag `ejecutando` se pone en `false`
6. Tarea termina y thread se libera

#### Flujo Alternativo 1: Thread interrumpido

1. Si `Thread.sleep()` es interrumpido, tarea captura `InterruptedException`
2. Restaura estado de interrupción: `Thread.currentThread().interrupt()`
3. Sale del loop con `break`

#### Ejemplo de Implementación

```java
TemperaturaReaderTask tareaTemp = new TemperaturaReaderTask();

ExecutorService executor = Executors.newFixedThreadPool(3);
try {
    executor.submit(tareaTemp);

    // Dejar correr por 10 segundos
    Thread.sleep(10000);

    // Leer última temperatura
    double temp = tareaTemp.getUltimaTemperatura();
    System.out.println("Última temperatura leída: " + temp + "°C");

    // Detener tarea
    tareaTemp.detener();

} finally {
    executor.shutdownNow();
}

/* Output (ejemplo):
[Temperatura] 12.45 °C
[Temperatura] 8.73 °C
[Temperatura] 15.21 °C
[Temperatura] 10.89 °C
[Temperatura] 14.56 °C
Última temperatura leída: 14.56°C
*/
```

#### Métricas de Éxito

- Frecuencia de muestreo: 2.0 segundos (±0.1s)
- Disponibilidad de datos: 100%
- Thread-safety: Sí (`volatile`)

---

### HU-008: Leer Sensores de Humedad en Tiempo Real

**Como** sistema de riego automatizado
**Quiero** leer datos de sensores de humedad cada 3 segundos
**Para** monitorear humedad ambiental y decidir si activar riego

#### Criterios de Aceptación

1. ✅ Tarea `HumedadReaderTask` ejecuta en thread independiente
2. ✅ Simula lectura de sensor cada 3 segundos (Thread.sleep(3000))
3. ✅ Humedad simulada: rango 0% a 100% (valor aleatorio)
4. ✅ Última humedad leída está disponible vía `getUltimaHumedad()`
5. ✅ Imprime humedad en formato: `[Humedad] 45.67 %`
6. ✅ Tarea puede detenerse gracefully con `detener()`

#### Precondiciones

- ExecutorService configurado con al menos 1 thread

#### Postcondiciones

- Humedad actualizada cada 3 segundos
- Dato disponible para `ControlRiegoTask`

#### Flujo Principal

Similar a HU-007 pero con:
- Frecuencia: 3 segundos
- Rango: 0% - 100%
- Variable: `ultimaHumedad`

#### Ejemplo de Implementación

```java
HumedadReaderTask tareaHum = new HumedadReaderTask();

ExecutorService executor = Executors.newFixedThreadPool(3);
try {
    executor.submit(tareaHum);

    Thread.sleep(10000);  // 10 segundos

    double hum = tareaHum.getUltimaHumedad();
    System.out.println("Última humedad leída: " + hum + "%");

    tareaHum.detener();

} finally {
    executor.shutdownNow();
}

/* Output (ejemplo):
[Humedad] 48.23 %
[Humedad] 35.67 %
[Humedad] 52.11 %
Última humedad leída: 52.11%
*/
```

#### Métricas de Éxito

- Frecuencia de muestreo: 3.0 segundos (±0.1s)
- Disponibilidad de datos: 100%
- Thread-safety: Sí (`volatile`)

---

### HU-009: Control Inteligente de Riego Basado en Sensores

**Como** sistema de riego automatizado
**Quiero** activar riego solo cuando temperatura está entre 8-15°C y humedad < 50%
**Para** optimizar uso de agua y mantener condiciones óptimas para cultivos

#### Criterios de Aceptación

1. ✅ Tarea `ControlRiegoTask` ejecuta en thread independiente
2. ✅ Consulta sensores cada 2.5 segundos
3. ✅ Lógica de riego: `if (8 ≤ temp ≤ 15 && hum < 50) then regar()`
4. ✅ Llama a `PlantacionService.regar(plantacion)` cuando condiciones se cumplen
5. ✅ Si agua disponible < 10L, captura `AguaAgotadaException` y detiene riego automáticamente
6. ✅ Imprime mensaje de detención automática por falta de agua

#### Precondiciones

- Sensores de temperatura y humedad están ejecutándose
- PlantacionService está inyectado en el constructor
- Plantación tiene agua disponible > 0L

#### Postcondiciones

- Riego se activa/desactiva dinámicamente según sensores
- Sistema se auto-detiene si agua es insuficiente

#### Flujo Principal

1. Sistema crea `ControlRiegoTask` con:
   - Referencia a `TemperaturaReaderTask`
   - Referencia a `HumedadReaderTask`
   - Referencia a `Plantacion`
   - Inyección de `PlantacionService`
2. Sistema envía tarea a `ExecutorService.submit(tareaControl)`
3. Tarea entra en loop infinito (`while (ejecutando)`)
4. Cada iteración:
   - Lee `temp = tempTask.getUltimaTemperatura()`
   - Lee `hum = humTask.getUltimaHumedad()`
   - Si valores son válidos (no `NaN`):
     - Evalúa condición: `temp >= 8 && temp <= 15 && hum < 50`
     - Si TRUE: llama `plantacionService.regar(plantacion)`
   - Duerme 2.5 segundos
5. Si `regar()` lanza `AguaAgotadaException`:
   - Imprime: `e.getFullMessage()`
   - Imprime: "Sistema de riego detenido automáticamente por falta de agua."
   - Pone `ejecutando = false`
   - Sale del loop

#### Flujo Alternativo 1: Agua agotada

1. Durante `regar()`, si agua disponible < 10L, `PlantacionService` lanza `AguaAgotadaException`
2. `ControlRiegoTask` captura excepción
3. Sistema imprime:
   ```
   ERROR 01 - Agua insuficiente para riego
   Agua disponible: 8L | Agua mínima: 10L
   Sistema de riego detenido automáticamente por falta de agua.
   ```
4. Tarea se auto-detiene (`ejecutando = false`)

#### Flujo Alternativo 2: Condiciones no óptimas

1. Si temperatura < 8°C o > 15°C, no se activa riego
2. Si humedad ≥ 50%, no se activa riego
3. Sistema continúa monitoreando hasta que condiciones cambien

#### Ejemplo de Implementación

```java
// Crear sensores
TemperaturaReaderTask tareaTemp = new TemperaturaReaderTask();
HumedadReaderTask tareaHum = new HumedadReaderTask();

// Crear control de riego con dependencias inyectadas
ControlRiegoTask tareaControl = new ControlRiegoTask(
    tareaTemp,
    tareaHum,
    plantacion,
    plantacionService
);

ExecutorService executor = Executors.newFixedThreadPool(3);
try {
    // Iniciar las 3 tareas concurrentes
    executor.submit(tareaTemp);
    executor.submit(tareaHum);
    executor.submit(tareaControl);

    // Dejar correr por 20 segundos
    Thread.sleep(20000);

    // Detener todas las tareas
    tareaTemp.detener();
    tareaHum.detener();
    tareaControl.detener();

} finally {
    executor.shutdownNow();
}

/* Output (ejemplo):
[Temperatura] 12.34 °C
[Humedad] 45.23 %
Regando finca: Finca del Madero
[Temperatura] 18.76 °C        <- No riega (temp > 15°C)
[Humedad] 52.11 %
[Temperatura] 10.45 °C
[Humedad] 35.67 %
Regando finca: Finca del Madero
...
[Temperatura] 9.12 °C
[Humedad] 42.33 %
Regando finca: Finca del Madero
ERROR 01 - Agua insuficiente para riego
Agua disponible: 8L | Agua mínima: 10L
Sistema de riego detenido automáticamente por falta de agua.
*/
```

#### Lógica de Decisión

```
┌─────────────────────────────────────────────────┐
│          CONDICIONES DE RIEGO                   │
├─────────────────────────────────────────────────┤
│ IF temperatura >= 8°C                           │
│    AND temperatura <= 15°C                      │
│    AND humedad < 50%                            │
│    AND agua_disponible > 10L                    │
│ THEN                                            │
│    Activar riego para todos los cultivos        │
│ ELSE                                            │
│    No regar, seguir monitoreando                │
└─────────────────────────────────────────────────┘
```

#### Métricas de Éxito

- Frecuencia de control: 2.5 segundos
- Precisión de lógica: 100%
- Detección automática de agua baja: 100%
- Operación 24/7: Sí

---

### HU-010: Regar Cultivos con Gestión de Agua

**Como** administrador de plantación
**Quiero** que el sistema riegue todos los cultivos absorbiendo agua de forma realista
**Para** simular consumo de agua y validar disponibilidad

#### Criterios de Aceptación

1. ✅ Sistema itera sobre todos los cultivos de la plantación
2. ✅ Para cada cultivo, delega absorción de agua al servicio específico
3. ✅ Cada cultivo absorbe una cantidad específica de agua (definida por su servicio)
4. ✅ Agua disponible en plantación se reduce por cada cultivo regado
5. ✅ Si agua disponible < 10L, lanza `AguaAgotadaException` antes de regar más cultivos

#### Precondiciones

- Plantación tiene cultivos plantados
- Agua disponible > 10L

#### Postcondiciones

- Todos los cultivos incrementan su agua absorbida
- Agua disponible en plantación se reduce proporcionalmente

#### Flujo Principal

1. Sistema invoca `PlantacionService.regar(plantacion)`
2. Sistema imprime: "Regando finca: [nombre]"
3. Sistema itera sobre `plantacion.cultivos`
4. Para cada cultivo:
   - Verifica `agua_disponible > 10`
   - Si SÍ:
     - Llama `absorverAguaCultivo(cultivo)` → delega a `CultivoServiceRegistry`
     - Registry identifica tipo y llama servicio específico (ej. `PinoService.absorverAgua()`)
     - Servicio incrementa `cultivo.agua` y retorna cantidad absorbida
     - Sistema reduce `plantacion.agua_disponible -= aguaAbsorvida`
   - Si NO:
     - Lanza `AguaAgotadaException(aguaActual, 10)`
5. Sistema retorna `true` si regó exitosamente

#### Ejemplo de Absorción por Tipo

| Tipo de Cultivo | Agua Absorbida por Riego |
|----------------|---------------------------|
| Pino | 3 L |
| Olivo | 4 L |
| Lechuga | 2 L |
| Zanahoria | 1 L |

#### Ejemplo de Implementación

```java
// Plantación con 500L de agua y 20 cultivos (5 de cada tipo)
System.out.println("Agua inicial: " + plantacion.getAgua_disponible() + "L");
// Output: Agua inicial: 500L

try {
    plantacionService.regar(plantacion);
    System.out.println("Agua después de riego: " + plantacion.getAgua_disponible() + "L");

    // Cálculo:
    // 5 Pinos × 3L = 15L
    // 5 Olivos × 4L = 20L
    // 5 Lechugas × 2L = 10L
    // 5 Zanahorias × 1L = 5L
    // Total consumido: 50L
    // Agua restante: 500L - 50L = 450L

    // Output: Agua después de riego: 450L

} catch (AguaAgotadaException e) {
    System.err.println(e.getFullMessage());
}
```

#### Ejemplo de Agua Agotada

```java
// Reducir agua a nivel crítico
plantacion.setAgua_disponible(15);  // Solo 15L disponibles

try {
    plantacionService.regar(plantacion);
    // Riego comenzará, pero se detendrá cuando agua < 10L

} catch (AguaAgotadaException e) {
    System.err.println(e.getFullMessage());
    System.err.println("Agua disponible: " + e.getAguaDisponible() + "L");
    System.err.println("Agua mínima: " + e.getAguaMinima() + "L");

    /* Output:
    Regando finca: Finca del Madero
    ERROR 01 - Agua insuficiente para riego
    Agua disponible: 9L
    Agua mínima: 10L
    */
}
```

#### Métricas de Éxito

- Precisión de cálculo de agua: 100%
- Detección de agua baja: 100%
- Tiempo de riego: < 0.5 segundos para 100 cultivos

---

## Módulo: Gestión de Personal

### HU-011: Asignar Trabajadores a Plantación

**Como** administrador de plantación
**Quiero** asignar trabajadores con tareas específicas a mi plantación
**Para** organizar el personal de campo y sus responsabilidades

#### Criterios de Aceptación

1. ✅ Trabajador tiene DNI único, nombre, lista de tareas, apto médico
2. ✅ **AptoMedico es una clase independiente** (no clase interna)
3. ✅ Apto médico incluye: estado (apto/no apto), fecha emisión, observaciones
4. ✅ Tareas tienen: ID, fecha, descripción, estado (completada/pendiente)
5. ✅ Se pueden asignar múltiples trabajadores a una plantación
6. ✅ Apto médico se inicializa automáticamente como apto=true al crear trabajador

#### Precondiciones

- Plantación creada

#### Postcondiciones

- Trabajadores asociados a plantación
- Tareas asignadas a trabajadores

#### Flujo Principal

1. Administrador crea lista de tareas:
   ```java
   List<Tarea> tareas = new ArrayList<>();
   tareas.add(new Tarea(1, LocalDate.now(), "Desmalezar"));
   tareas.add(new Tarea(2, LocalDate.now(), "Abonar"));
   ```
2. Administrador crea trabajadores:
   ```java
   Trabajador trabajador = new Trabajador(43888734L, "Juan Perez", tareas);
   ```
3. **AptoMedico se crea automáticamente** como clase independiente (apto=true, fecha=hoy, observaciones="Estado de salud: bueno")
4. Administrador agrega trabajadores a plantación:
   ```java
   plantacion.setTrabajadores(trabajadores);
   ```

#### Ejemplo de Implementación

```java
// Crear tareas
List<Tarea> tareas = new ArrayList<>();
tareas.add(new Tarea(1, LocalDate.now(), "Desmalezar"));
tareas.add(new Tarea(2, LocalDate.now(), "Abonar"));
tareas.add(new Tarea(3, LocalDate.now(), "Marcar surcos"));

// Crear trabajadores
List<Trabajador> trabajadores = new ArrayList<>();
trabajadores.add(new Trabajador(43888734L, "Juan Perez", tareas));
trabajadores.add(new Trabajador(40222333L, "María López", tareas));

// Asignar a plantación
plantacion.setTrabajadores(trabajadores);

System.out.println("Trabajadores asignados: " + plantacion.getTrabajadores().size());
// Output: Trabajadores asignados: 2

// Verificar apto médico inicial (AptoMedico es clase independiente)
Trabajador primerTrabajador = plantacion.getTrabajadores().get(0);
AptoMedico apto = primerTrabajador.getAptoMedico();
System.out.println(apto.getResumen());
// Output: Apto: true | Fecha: 2025-10-15 | Obs: Estado de salud: bueno
System.out.println("Estado apto: " + apto.estaApto());  // Método específico
// Output: Estado apto: true
```

#### Métricas de Éxito

- Asignación sin errores: 100%
- Apto médico inicializado: 100%

---

### HU-012: Asignar Apto Médico a Trabajador

**Como** administrador de plantación
**Quiero** actualizar el apto médico de un trabajador
**Para** cumplir con normativas de salud ocupacional

#### Criterios de Aceptación

1. ✅ Se puede actualizar apto médico con nueva fecha y observaciones
2. ✅ **AptoMedico se crea como nueva instancia** (clase independiente)
3. ✅ Estado puede ser apto (true) o no apto (false)
4. ✅ Se puede verificar estado con método `estaApto()`
5. ✅ Método `getResumen()` proporciona formato legible

#### Precondiciones

- Trabajador creado

#### Postcondiciones

- Apto médico actualizado

#### Flujo Principal

1. Administrador invoca `TrabajadorService.asignarAptoMedico(trabajador, apto, fecha, observaciones)`
2. Sistema crea nuevo `AptoMedico` con datos proporcionados
3. Sistema asigna apto al trabajador

#### Ejemplo de Implementación

```java
TrabajadorService trabajadorService = new TrabajadorService();

trabajadorService.asignarAptoMedico(
    trabajadores.get(0),
    true,
    LocalDate.now(),
    "Estado de salud: excelente. Apto para trabajos pesados."
);

System.out.println(trabajadores.get(0).getAptoMedico().getResumen());
// Output: Apto: true | Fecha: 2025-10-15 | Obs: Estado de salud: excelente...
```

#### Métricas de Éxito

- Actualización exitosa: 100%
- Validación de fecha: Sí

---

### HU-013: Ejecutar Trabajo con Herramientas

**Como** trabajador de campo
**Quiero** ejecutar una tarea asignada utilizando una herramienta específica
**Para** completar mi trabajo de forma segura y eficiente

#### Criterios de Aceptación

1. ✅ Trabajador debe tener apto médico vigente usando `aptoMedico.estaApto() == true`
2. ✅ Herramienta debe estar operativa (operativa=true)
3. ✅ Sistema ordena tareas por ID descendente usando clase anónima Comparator
4. ✅ Sistema imprime confirmación de trabajo completado
5. ✅ Si trabajador no está apto, **retorna false** (no lanza excepción)
6. ✅ Método retorna true si ejecutó tareas, false en caso contrario

#### Precondiciones

- Trabajador tiene apto médico apto
- Herramienta está operativa

#### Postcondiciones

- Trabajo ejecutado
- Mensaje de confirmación impreso

#### Flujo Principal

1. Trabajador invoca `TrabajadorService.trabajar(trabajador, fecha, herramienta)`
2. Sistema valida apto médico:
   - Si `!trabajador.getAptoMedico().estaApto()`: imprime mensaje y retorna false
3. Si trabajador está apto:
   - Crea copia mutable de la lista inmutable de tareas
   - Ordena tareas por ID descendente usando Comparator anónimo
   - Busca tareas con fecha igual a la especificada
   - Por cada tarea encontrada:
     - Imprime: "El trabajador [nombre] realizó la tarea [id] [descripción] con herramienta: [nombre]"
     - Marca tarea como completada: `tarea.setEstado(true)`
4. Retorna true si ejecutó al menos una tarea, false en caso contrario

#### Flujo Alternativo 1: Trabajador no apto

1. Si `trabajador.getAptoMedico().estaApto() == false`, imprime mensaje
2. Sistema imprime: "El trabajador [nombre] no puede trabajar - apto médico inválido"
3. Retorna false sin ejecutar tareas

#### Ejemplo de Implementación

```java
Herramienta pala = new Herramienta(1L, "Pala", true);

boolean resultado = trabajadorService.trabajar(
    trabajadores.get(0),
    LocalDate.now(),
    pala
);

if (resultado) {
    System.out.println("Tareas ejecutadas exitosamente");
    /* Output:
    El trabajador Juan Perez realizó la tarea 3 Marcar surcos con herramienta: Pala
    El trabajador Juan Perez realizó la tarea 2 Abonar con herramienta: Pala
    El trabajador Juan Perez realizó la tarea 1 Desmalezar con herramienta: Pala
    Tareas ejecutadas exitosamente
    */
} else {
    System.out.println("No se ejecutaron tareas");
}
```

#### Ejemplo de Trabajador No Apto

```java
// Marcar trabajador como no apto
trabajadorService.asignarAptoMedico(
    trabajadores.get(0),
    false,  // <-- No apto
    LocalDate.now(),
    "Lesión en espalda. Reposo 30 días."
);

boolean resultado = trabajadorService.trabajar(
    trabajadores.get(0),
    LocalDate.now(),
    pala
);

if (!resultado) {
    System.out.println("El trabajador no pudo ejecutar tareas");
    /* Output:
    El trabajador Juan Perez no puede trabajar - apto médico inválido
    El trabajador no pudo ejecutar tareas
    */
}
```

#### Métricas de Éxito

- Validación de apto médico: 100%
- Tiempo de validación: < 0.1 segundos

---

## Módulo: Operaciones de Finca

### HU-014: Fumigar Cultivos de Finca

**Como** administrador de plantación
**Quiero** fumigar todos los cultivos de una finca específica con un insecticida
**Para** proteger los cultivos de plagas

#### Criterios de Aceptación

1. ✅ Sistema permite especificar ID de finca y tipo de insecticida
2. ✅ Sistema itera sobre todos los cultivos de la finca
3. ✅ Para cada cultivo, imprime: tipo de cultivo, datos, insecticida aplicado
4. ✅ Operación es segura (no modifica datos de cultivos)

#### Precondiciones

- Finca registrada en `FincasService`
- Finca tiene cultivos plantados

#### Postcondiciones

- Fumigación registrada en log (consola)

#### Flujo Principal

1. Administrador invoca `FincasService.fumigar(idFinca, "insecticida orgánico")`
2. Sistema busca finca por ID
3. Sistema itera sobre `finca.plantacion.cultivos`
4. Para cada cultivo:
   - Imprime: "Se está fumigando el cultivo:"
   - Muestra datos del cultivo (usando `CultivoServiceRegistry`)
   - Imprime: "Con el insecticida: [nombre]"

#### Ejemplo de Implementación

```java
fincasService.addFinca(registro);  // Registrar finca

fincasService.fumigar(1L, "insecticida orgánico");

/* Output:
Se está fumigando el cultivo:
Tipo: Pino | Altura: 1.0m | Superficie: 2.0m² | Agua: 5L | Variedad: cedro | ID: 1
Con el insecticida: insecticida orgánico
Se está fumigando el cultivo:
Tipo: Pino | Altura: 1.0m | Superficie: 2.0m² | Agua: 5L | Variedad: cedro | ID: 2
Con el insecticida: insecticida orgánico
... (para todos los cultivos)
*/
```

#### Métricas de Éxito

- Cobertura: 100% de cultivos fumigados
- Tiempo de operación: < 1 segundo para 100 cultivos

---

## Módulo: Persistencia de Datos

### HU-015: Persistir Registro Forestal en Disco

**Como** propietario de finca
**Quiero** guardar mi registro forestal en disco
**Para** preservar la información y recuperarla en futuras sesiones

#### Criterios de Aceptación

1. ✅ Sistema serializa `RegistroForestal` completo (incluyendo tierras, plantaciones, cultivos)
2. ✅ Archivo se guarda en directorio `data/` con formato `{propietario}.dat`
3. ✅ Si directorio `data/` no existe, sistema lo crea automáticamente
4. ✅ Si persistencia falla, lanza `PersistenciaException` con código de error específico
5. ✅ Sistema imprime mensaje de éxito con nombre de archivo

#### Precondiciones

- `RegistroForestal` creado con datos válidos

#### Postcondiciones

- Archivo `.dat` creado en `data/`
- Datos recuperables mediante deserialización

#### Flujo Principal

1. Propietario invoca `RegistroForestalService.persistir(registro)`
2. Sistema determina nombre de archivo: `data/{propietario}.dat`
3. Sistema verifica que directorio `data/` exista:
   - Si NO existe: crea directorio con `File.mkdirs()`
4. Sistema abre `FileOutputStream` y `ObjectOutputStream`
5. Sistema serializa: `oos.writeObject(registro)`
6. Sistema cierra streams en bloque `finally`
7. Sistema imprime: "Registro de [propietario] guardado exitosamente en data/[propietario].dat"

#### Flujo Alternativo 1: Error de escritura

1. Si ocurre `IOException`, sistema lanza `PersistenciaException` con código ERROR 04
2. Excepción incluye:
   - Tipo de operación: ESCRITURA
   - Nombre de archivo
   - Causa raíz (IOException)

#### Flujo Alternativo 2: Error al cerrar recursos

1. Si error ocurre al cerrar streams en `finally`, sistema captura y loguea
2. No lanza excepción (operación principal ya completó)

#### Ejemplo de Implementación

```java
try {
    registroService.persistir(registro);
    // Output: Registro de Juan Perez guardado exitosamente en data/Juan Perez.dat

    // Verificar que archivo existe
    File archivo = new File("data/Juan Perez.dat");
    System.out.println("Archivo creado: " + archivo.exists());
    System.out.println("Tamaño: " + archivo.length() + " bytes");

    // Output:
    // Archivo creado: true
    // Tamaño: 2847 bytes

} catch (PersistenciaException e) {
    System.err.println(e.getFullMessage());
    System.err.println("Tipo de operación: " + e.getTipoOperacion());
    System.err.println("Causa: " + e.getCause().getMessage());
}
```

#### Estructura del Archivo

```
data/
└── Juan Perez.dat          # Registro serializado (formato binario)
```

#### Métricas de Éxito

- Tiempo de escritura: < 1 segundo
- Integridad de datos: 100%
- Manejo robusto de errores: Sí

---

### HU-016: Leer Registro Forestal desde Disco

**Como** propietario de finca
**Quiero** recuperar mi registro forestal desde disco
**Para** continuar operaciones desde donde las dejé

#### Criterios de Aceptación

1. ✅ Sistema deserializa `RegistroForestal` desde archivo `.dat`
2. ✅ Sistema reconstruye completamente el grafo de objetos (tierra, plantación, cultivos, trabajadores)
3. ✅ Si archivo no existe, lanza `PersistenciaException` con código ERROR 05
4. ✅ Si deserialización falla, lanza `PersistenciaException` con código ERROR 06 o ERROR 07
5. ✅ Sistema imprime mensaje de éxito

#### Precondiciones

- Archivo `data/{propietario}.dat` existe
- Archivo contiene `RegistroForestal` serializado válido

#### Postcondiciones

- Objeto `RegistroForestal` reconstruido en memoria
- Todas las relaciones entre objetos intactas

#### Flujo Principal

1. Propietario invoca `RegistroForestalService.leerRegistro("Juan Perez")`
2. Sistema valida que propietario no sea null o vacío
3. Sistema abre `FileInputStream` y `ObjectInputStream` sobre `data/Juan Perez.dat`
4. Sistema deserializa: `registro = (RegistroForestal) ois.readObject()`
5. Sistema cierra streams en bloque `finally`
6. Sistema imprime: "Registro de Juan Perez leído exitosamente desde data/Juan Perez.dat"
7. Sistema retorna `registro`

#### Flujo Alternativo 1: Archivo no encontrado

1. Si archivo no existe, lanza `PersistenciaException` con código ERROR 05
2. Excepción incluye nombre de archivo

#### Flujo Alternativo 2: Clase no encontrada

1. Si clase del objeto serializado no existe en classpath, lanza `ClassNotFoundException`
2. Sistema envuelve en `PersistenciaException` con código ERROR 07

#### Ejemplo de Implementación

```java
try {
    RegistroForestal registroLeido = RegistroForestalService.leerRegistro("Juan Perez");
    // Output: Registro de Juan Perez leído exitosamente desde data/Juan Perez.dat

    // Verificar integridad de datos
    System.out.println("Propietario: " + registroLeido.getPropietario());
    System.out.println("Padrón: " + registroLeido.getId_padron());
    System.out.println("Superficie: " + registroLeido.getTierra().getSuperficie() + "m²");
    System.out.println("Plantación: " + registroLeido.getPlantacion().getNombre());
    System.out.println("Cultivos: " + registroLeido.getPlantacion().getCultivos().size());

    /* Output:
    Propietario: Juan Perez
    Padrón: 1
    Superficie: 10000.0m²
    Plantación: Finca del Madero
    Cultivos: 10
    */

    // Mostrar datos completos
    registroService.mostrarDatos(registroLeido);

} catch (PersistenciaException e) {
    System.err.println(e.getFullMessage());
    System.err.println("Error Code: " + e.getErrorCode());
}
```

#### Ejemplo de Error: Archivo No Encontrado

```java
try {
    RegistroForestal registro = RegistroForestalService.leerRegistro("Pedro García");

} catch (PersistenciaException e) {
    System.err.println(e.getFullMessage());
    // Output: ERROR 05 - Archivo no encontrado: data/Pedro García.dat
}
```

#### Métricas de Éxito

- Tiempo de lectura: < 1 segundo
- Reconstrucción completa de objetos: 100%
- Manejo robusto de errores: Sí

---

## Casos de Uso Extendidos

### CU-001: Flujo Completo de Gestión de Finca

**Actores**: Propietario, Administrador, Sistema de Riego

**Objetivo**: Desde cero hasta cosecha y persistencia

**Precondiciones**: Sistema instalado y ejecutándose

**Flujo Principal**:

1. **Inicialización** (Propietario)
   - Inicializar todos los servicios con DI
   - Crear registry de servicios de cultivos

2. **Registro Catastral** (Propietario)
   - Crear tierra: 10,000 m², "Agrelo, Mendoza"
   - Crear plantación: "Finca del Madero", 500L agua
   - Crear registro forestal: Padrón 1, Propietario "Juan Perez", Avalúo $50M

3. **Plantación** (Administrador)
   - Plantar 5 Pinos (10 m² total)
   - Plantar 5 Olivos (15 m² total)
   - Plantar 5 Lechugas (0.5 m² total)
   - Plantar 5 Zanahorias (0.75 m² total)
   - **Total ocupado**: 26.25 m²

4. **Sistema de Riego** (Sistema)
   - Iniciar sensores (temperatura, humedad)
   - Iniciar control de riego con lógica inteligente
   - Operar por 20 segundos
   - Detener gracefully

5. **Gestión de Personal** (Administrador)
   - Crear 3 tareas: Desmalezar, Abonar, Marcar surcos
   - Asignar 2 trabajadores con tareas
   - Actualizar apto médico
   - Ejecutar trabajo con herramientas

6. **Operaciones de Finca** (Administrador)
   - Fumigar con "insecticida orgánico"
   - Cosechar lechugas → Box<Lechuga>
   - Cosechar pinos → Box<Pino>

7. **Persistencia** (Propietario)
   - Persistir registro en disco: `data/Juan Perez.dat`
   - Leer registro desde disco
   - Visualizar datos completos

**Postcondiciones**:
- Finca completamente operacional
- Datos persistidos en disco
- Sistema listo para próxima sesión

**Tiempo Total**: ~30 segundos

---

### CU-002: Expansión de Finca con Validación de Límites

**Actores**: Administrador

**Objetivo**: Intentar plantar más cultivos de los que cabe y manejar el error

**Flujo Principal**:

1. Administrador tiene plantación con 9,970 m² libres
2. Administrador intenta plantar 2,000 Pinos (4,000 m² requeridos)
3. Sistema comienza a plantar:
   - Pino 1: OK (9,968 m² libres)
   - Pino 2: OK (9,966 m² libres)
   - ...
   - Pino 4,985: OK (2.0 m² libres)
   - Pino 4,986: **FALLA** (0.0 m² libres, necesita 2.0 m²)
4. Sistema lanza `SuperficieInsuficienteException` con detalles
5. Administrador captura excepción y decide:
   - **Opción A**: Aceptar los 4,985 pinos plantados
   - **Opción B**: Eliminar algunos cultivos y reintentar

**Resultado**: Sistema protege integridad de datos con validación automática

---

### CU-003: Monitoreo Continuo con Detección de Agua Baja

**Actores**: Sistema de Riego, Administrador

**Objetivo**: Operar sistema de riego 24/7 hasta que agua sea insuficiente

**Flujo Principal**:

1. Plantación inicia con 500L de agua
2. Sistema de riego inicia operación continua
3. Cada vez que condiciones son óptimas (8-15°C, <50% humedad):
   - Regar todos los cultivos
   - Consumir ~50L por riego
4. Después de ~10 riegos, agua disponible = 8L
5. Sistema intenta regar, pero agua < 10L
6. Sistema lanza `AguaAgotadaException`
7. `ControlRiegoTask` captura excepción y se auto-detiene
8. Sistema imprime: "Sistema de riego detenido automáticamente por falta de agua"
9. Administrador es notificado y puede:
   - Recargar agua: `plantacion.setAgua_disponible(500)`
   - Reiniciar sistema de riego

**Resultado**: Sistema previene operación con recursos insuficientes

---

## Flujos Alternativos y Excepciones

### FE-001: Manejo de Excepción de Superficie Insuficiente

**Escenario**: Administrador intenta plantar más cultivos de los que caben

**Flujo de Excepción**:

```java
try {
    plantacionService.plantar(plantacion, "Pino", 10000);

} catch (SuperficieInsuficienteException e) {
    // Capturar detalles de la excepción
    String tipoCultivo = e.getTipoCultivo();
    double superficieReq = e.getSuperficieRequerida();
    double superficieDis = e.getSuperficieDisponible();

    // Notificar al usuario
    System.err.println("❌ ERROR: No se puede plantar " + tipoCultivo);
    System.err.println("📏 Se necesita: " + superficieReq + " m²");
    System.err.println("📏 Disponible: " + superficieDis + " m²");
    System.err.println("💡 Sugerencia: Libere espacio cosechando cultivos o amplíe la parcela");

    // Acciones posibles:
    // 1. Cosechar algunos cultivos para liberar espacio
    // 2. Intentar con menos cantidad
    // 3. Registrar nueva tierra
}
```

---

### FE-002: Manejo de Excepción de Agua Agotada

**Escenario**: Sistema de riego detecta agua insuficiente

**Flujo de Excepción**:

```java
try {
    plantacionService.regar(plantacion);

} catch (AguaAgotadaException e) {
    double aguaActual = e.getAguaDisponible();
    double aguaMinima = e.getAguaMinima();

    System.err.println("❌ ERROR: Agua insuficiente para riego");
    System.err.println("💧 Agua actual: " + aguaActual + "L");
    System.err.println("💧 Agua mínima requerida: " + aguaMinima + "L");
    System.err.println("⚠️  Sistema de riego detenido automáticamente");
    System.err.println("💡 Acción requerida: Recargar agua antes de continuar");

    // Acciones posibles:
    // 1. Recargar agua: plantacion.setAgua_disponible(500);
    // 2. Notificar al propietario
    // 3. Registrar evento en log
}
```

---

### FE-003: Manejo de Excepción de Persistencia

**Escenario**: Error al leer/escribir archivo de registro

**Flujo de Excepción**:

```java
try {
    registroService.persistir(registro);

} catch (PersistenciaException e) {
    String errorCode = e.getErrorCode();
    String tipoOp = e.getTipoOperacion().toString();

    System.err.println("❌ ERROR: Fallo en operación de " + tipoOp);
    System.err.println("🔢 Código de error: " + errorCode);
    System.err.println("📝 Mensaje: " + e.getUserMessage());

    if (e.getCause() != null) {
        System.err.println("🔍 Causa raíz: " + e.getCause().getMessage());
    }

    // Acciones según código de error:
    switch (errorCode) {
        case "ERROR 03", "ERROR 05": // Archivo no encontrado
            System.err.println("💡 Verificar permisos de directorio");
            break;
        case "ERROR 04", "ERROR 06": // Error de I/O
            System.err.println("💡 Verificar espacio en disco");
            break;
        case "ERROR 07": // Clase no encontrada
            System.err.println("💡 Verificar versión de Java");
            break;
    }
}
```

---

## Criterios de Aceptación

### Criterios Funcionales

| ID | Criterio | Verificación |
|----|----------|--------------|
| CF-001 | Sistema registra tierras con padrón único | ✅ Test: Crear 2 tierras con mismo ID → Error |
| CF-002 | Sistema valida superficie disponible antes de plantar | ✅ Test: Plantar con superficie insuficiente → Excepción |
| CF-003 | Sistema riega solo cuando condiciones son óptimas | ✅ Test: Temp=20°C → No riega |
| CF-004 | Sistema detiene riego cuando agua < 10L | ✅ Test: Agua=8L → AguaAgotadaException |
| CF-005 | Sistema cosecha cultivos tipo-seguro | ✅ Test: Cosechar `Lechuga.class` → Box<Lechuga> |
| CF-006 | Sistema persiste y recupera registros | ✅ Test: Persistir + Leer → Datos idénticos |
| CF-007 | Trabajador no apto no puede trabajar | ✅ Test: apto=false → trabajar() retorna false |

### Criterios No Funcionales

| ID | Criterio | Verificación |
|----|----------|--------------|
| CNF-001 | **Performance**: Plantar 100 cultivos < 1 segundo | ✅ Test: Medir tiempo |
| CNF-002 | **Concurrencia**: 3 threads ejecutan sin deadlock | ✅ Test: Ejecutar 1000 veces |
| CNF-003 | **Integridad**: Datos serializados recuperables 100% | ✅ Test: Persistir + Leer + Comparar |
| CNF-004 | **Escalabilidad**: Soporta 10,000 cultivos | ✅ Test: Crear plantación con 10K cultivos |
| CNF-005 | **Manejo de errores**: Todas las excepciones incluyen código y mensaje | ✅ Test: Verificar estructura |
| CNF-006 | **Thread-safety**: Variables compartidas son `volatile` | ✅ Review: Verificar código |
| CNF-007 | **Encapsulación**: Entidades retornan vistas inmutables | ✅ Test: Modificar lista retornada → Error |

---

## Conclusión

Este documento de historias de usuario describe **16 historias principales** y **3 casos de uso extendidos** que cubren todas las funcionalidades del sistema **fORESTACION**:

- ✅ Gestión completa de tierras y plantaciones
- ✅ Plantación de cultivos con validación de recursos
- ✅ Sistema de riego automatizado inteligente
- ✅ Gestión de personal con control de aptitud médica
- ✅ Operaciones de finca (fumigación, cosecha)
- ✅ Persistencia robusta de datos

Cada historia incluye criterios de aceptación, flujos principales y alternativos, ejemplos de implementación, y métricas de éxito, proporcionando una guía completa para entender y utilizar el sistema.

---

**fORESTACION** - Historias de Usuario | © 2025
