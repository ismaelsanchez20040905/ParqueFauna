# ParqueFauna

Sistema de gestión de un parque de fauna desarrollado en Java. Modela animales mediante herencia multinivel, interfaces de capacidad, colecciones y un menú interactivo por consola.

## Autor

Ismael Sanchez

## Tecnologías

- Java 26 (OpenJDK)
- Maven
- IntelliJ IDEA

## Cómo compilar y ejecutar

Requisitos: JDK 17 o superior y Maven.

```bash
mvn clean compile
mvn exec:java -Dexec.mainClass="org.example.app.Main"
```

También se puede ejecutar desde IntelliJ con clic derecho sobre `Main.java` y seleccionando Run.

## Estructura del proyecto

```text
ParqueFauna/
  src/main/java/org/example/
    contratos/    -> 6 interfaces de capacidad
    modelo/       -> Animal y clases abstractas intermedias
    animales/     -> 27 clases concretas
    servicios/    -> ParqueFauna (colecciones, lógica y estadísticas)
    app/          -> Main (menú interactivo)
  pom.xml
  README.md
```

## Jerarquía de clases

```text
Animal (abstracta)
  ├── Mamifero (abstracta)      -> 13 mamíferos
  ├── Ave (abstracta)           -> 9 aves
  ├── Reptil (abstracta)        -> 3 reptiles
  ├── Pez (abstracta)           -> 1 pez
  └── Invertebrados (abstracta) -> 1 invertebrado
```

## Interfaces de capacidad

`Volador`, `Nadador`, `Caminante`, `Trepador`, `Corredor`, `Buceador`.

Cada animal concreto implementa solo las interfaces que le corresponden según su especie.

## Reglas de energía

| Actividad | Costo |
| --- | --- |
| Volar | 15 |
| Nadar | 10 |
| Caminar | 5 |
| Trepar | 12 |
| Correr | 20 |
| Bucear | 18 |

Si la energía es insuficiente, la actividad se rechaza y se informa al usuario.

## Respuestas a las preguntas teóricas

### 1. ¿Qué es encapsulamiento y cómo se aplica en el proyecto?

Es ocultar los atributos de una clase y controlar su acceso mediante métodos públicos (getters y setters). En `Animal` todos los atributos son `private` (`id`, `nombre`, `edad`, `peso`, `energia`, `habitat`, `cantidadAlimentos`) y solo se accede a ellos mediante getters y setters que validan los datos: un ID negativo, un peso cero o una energía fuera de 0 a 100 lanzan `IllegalArgumentException`. Así los objetos nunca quedan en un estado inválido.

### 2. ¿Qué es sobrecarga y dónde se usa?

La sobrecarga es definir varios métodos con el mismo nombre pero distinta lista de parámetros. En `Animal` existen:

- `alimentar()` y `alimentar(int cantidad)`
- `descansar()` y `descansar(int minutos)`

Java elige cuál ejecutar según los argumentos. Permite ofrecer versiones simples y versiones con parámetros sin cambiar el nombre del método.

### 3. ¿Qué es sobrescritura y dónde se usa?

La sobrescritura es que una subclase redefina un método heredado de la superclase con la misma firma. Se usa `@Override` para que el compilador avise si hay errores. Ejemplos:

- `emitirSonido()` se sobrescribe en las 27 clases concretas.
- `obtenerTipoAnimal()` devuelve el nombre de cada especie.
- `copia()` devuelve una copia del animal con su tipo concreto.

### 4. ¿Por qué un mismo animal aparece en varias colecciones y qué implica?

En `ParqueFauna` un animal vive en varias listas a la vez: en `animales`, en `animalesPorId` y en las listas de las capacidades que tiene (por ejemplo, un Pato está en `voladores`, `nadadores` y `caminantes`). No son copias, son referencias al mismo objeto. Si el pato pierde energía al volar, el cambio se ve desde cualquier lista. Por eso al registrar, eliminar o duplicar hay que mantener todas las colecciones sincronizadas.

### 5. ¿Qué es retorno covariante y cómo se ve en `copia()`?

El retorno covariante permite que una subclase devuelva un tipo más específico que el declarado en la superclase. En `Animal` se declara `public abstract Animal copia()`, pero en cada clase concreta se declara `public Pato copia()`, `public Elefante copia()`, etc. Java lo permite porque `Pato` es un `Animal`. Ventaja: `Pato otro = pato.copia();` funciona sin casting.

### 6. ¿Qué es `instanceof` y por qué se hace casting después?

`instanceof` pregunta si un objeto es de un tipo determinado. Se usa en `ParqueFauna.clasificar()` para saber si un animal tiene una capacidad. Primero se comprueba con `instanceof` y luego se hace el casting a la interfaz correspondiente para poder guardarlo en la lista tipada, por ejemplo: `if (a instanceof Volador)` y después `voladores.add((Volador) a)`.

El casting convierte la referencia `Animal` en `Volador` para poder guardarla en `ArrayList<Volador>`. El `instanceof` se hace antes del casting para evitar `ClassCastException`: si se convirtiera sin preguntar, un Elefante lanzaría error porque no implementa `Volador`. En el menú se usa `instanceof Volador v` (Java 16+), que hace la comprobación y la conversión en una sola línea.

### 7. ¿Por qué usar `HashMap` además de `ArrayList`?

`ArrayList` guarda los animales en orden y permite recorrerlos, pero buscar por ID requiere recorrer toda la lista. `HashMap<Integer, Animal>` indexa por ID y permite encontrar un animal en tiempo casi constante: `animalesPorId.get(id)`. Por eso `buscarPorId` usa el mapa y `buscarPorNombre` usa la lista (el mapa solo indexa por ID). Además, el mapa sirve para verificar la unicidad del ID con `containsKey`.

### 8. ¿Qué es polimorfismo y cómo se ve en el proyecto?

El polimorfismo permite tratar objetos de distintas clases concretas como si fueran del tipo base (`Animal`). En `ParqueFauna.mostrarEstadisticas()` se recorre `ArrayList<Animal>` y se llama `a.obtenerTipoAnimal()` o `a.emitirSonido()` sin saber de qué especie se trata: en tiempo de ejecución, Java ejecuta la versión de la clase real (Pato, Elefante, etc.). También se ve en `duplicar()`: `original.copia()` llama a la `copia()` específica de cada subclase aunque la variable sea `Animal`.

## Notas de diseño

- El ID se valida positivo en `Animal` y único en `ParqueFauna` (con el `HashMap`).
- En la opción "Modificar información" no se permite cambiar el ID, porque el `HashMap` usa el ID como clave y quedaría desincronizado.
- La energía se mantiene siempre entre 0 y 100 mediante `Math.min(100, ...)` en `aumentarEnergia`.
- Los costos de energía están definidos como constantes en `Animal` para evitar números repetidos en 27 clases.