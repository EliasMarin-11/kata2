# Kata 2 — Ingeniería de Software 2

## Objetivo de la entrega

Implementar una solución en Java centrada en la separación estricta de responsabilidades entre la entrada mediante `InputStream`, la representación del dominio (`Book`), el cálculo del resumen en memoria y la salida mediante `OutputStream`, aplicando repetición deliberada con pequeñas variaciones y un flujo reproducible con Maven y Git/GitHub.

## Dependencias, versión de JDK y notas de entorno

- **Lenguaje y JDK:** Java 21 (`javac` / JDK 21 configurado en el entorno y en `pom.xml`).
- **Herramienta de construcción:** Apache Maven (`pom.xml`), sin dependencias externas adicionales a la librería estándar de Java.
- **Nota de entorno / compilación:** Al compilar con Maven en JDK 21, `javac` puede mostrar una advertencia indicando que `--release 21` es recomendable frente a `-source 21 -target 21` para configurar automáticamente los módulos del sistema. Asimismo, para garantizar la reproducibilidad en cualquier equipo, el proyecto evita rutas absolutas personales, ficheros generados o credenciales dentro del repositorio.

## Cómo compilar y ejecutar

Desde la raíz del repositorio:

```bash
mvn clean compile
java -cp target/classes software.ulpgc.kata2.Main
```

Modos de ejecución soportados por `Main`:

- **Sin argumentos:** lee el recurso por defecto `/books.csv` (`src/main/resources/books.csv`) y escribe el resumen a través de un `ByteArrayOutputStream` volcado a `System.out`.
- **Con ruta de fichero (`<ruta.csv>`):** intenta abrir un `FileInputStream` hacia el fichero indicado e informa por error estándar si no existe o no puede leerse.
- **Con `--memory`:** construye un `ByteArrayInputStream` a partir de un conjunto CSV en memoria (`IN_MEMORY_CSV`) y procesa el mismo flujo sin modificar cargador, cálculo ni escritor.

Ejecución en PowerShell:

```powershell
java -cp target/classes software.ulpgc.kata2.Main --memory
```

## Estructura de la entrega y clases principales

- `pom.xml`: configuración de compilación y recursos Maven.
- `.gitignore`: exclusión de carpetas/artefactos de compilación (`target/`, `out/`, `build/`, `bin/`, `*.class`, `*.jar`, `*.war`, `*.zip`, `*.exe`, `*.log`, etc.) y ficheros temporales del entorno.
- `src/main/resources/books.csv`: conjunto de datos CSV de ejemplo (`title,author,category,pages`).
- `src/main/java/software/ulpgc/kata2/domain/Book.java`: entidad del dominio (`title`, `author`, `category`, `pages`) con validación de invariantes al construirse.
- `src/main/java/software/ulpgc/kata2/io/input/ItemLoader.java`: interfaz de carga desacoplada sobre `InputStream`.
- `src/main/java/software/ulpgc/kata2/io/input/CsvBookLoader.java`: implementación que lee líneas desde un `InputStream`, valida cabecera/campos y construye instancias de `Book`.
- `src/main/java/software/ulpgc/kata2/transform/BookSummaryCalculator.java`: calcula el resumen agrupado por categoría a partir de la lista de libros sin depender de streams ni rutas.
- `src/main/java/software/ulpgc/kata2/io/output/SummaryWriter.java`: escribe el resumen formateado sobre un `OutputStream` sin acoplarse a consola, fichero o memoria.
- `src/main/java/software/ulpgc/kata2/Main.java`: punto de entrada encargado de conectar `InputStream`, `CsvBookLoader`, `BookSummaryCalculator`, `SummaryWriter` y `OutputStream`, gestionando errores previsibles.

## Repeticiones y variaciones realizadas

- **Repetición 1:** implementación base del flujo con `Book`, `ItemLoader` / `CsvBookLoader`, `BookSummaryCalculator` y `SummaryWriter`, depuración con *breakpoint* y renombrado asistido con el IDE (`countByCategory` -> `summarizeByCategory`).
- **Repetición 2:** variación de entrada/salida en `Main` soportando lectura por ruta de fichero (`FileInputStream`) con control de error si no existe y escritura intermedia mediante `ByteArrayOutputStream` hacia `System.out`.
- **Repetición 3:** variación de origen en memoria mediante la opción `--memory` (`ByteArrayInputStream` con datos CSV en memoria) manteniendo intactas las responsabilidades de carga, transformación y escritura.

## Flujo Git y GitHub

El trabajo se ha desarrollado en `develop` mediante commits incrementales por repetición (implementación y refactorización tras depuración) y se ha integrado en `master` mediante `merge` y `push` a `origin` (`https://github.com/EliasMarin-11/kata2.git`), dejando en `master` la versión final evaluable.

## Verificación en clonado limpio

Para comprobar que el repositorio compila y ejecuta desde cero fuera de la carpeta de trabajo original:

Ejecución en PowerShell:

```powershell
cd C:\Users\user\Desktop
git clone https://github.com/EliasMarin-11/kata2.git kata2-clean
cd kata2-clean
mvn clean compile
java -cp target/classes software.ulpgc.kata2.Main
java -cp target/classes software.ulpgc.kata2.Main --memory
```

## Evidencias de verificación y vídeo explicativo

- **Pruebas realizadas:** compilación limpia con `mvn clean compile`, ejecución por defecto sobre `/books.csv` (`Software: 2`, `Data: 2`), ejecución con `--memory` sobre `ByteArrayInputStream` (`Software: 2`, `Data: 1`), comprobación de error controlado ante ruta inexistente (`ruta-inexistente.csv`) y validación de páginas inválidas (`<= 0`) durante la depuración.
- **Auditoría del repositorio:** revisión del historial de commits, comprobación de ausencia de artefactos compilados, rutas personales absolutas o credenciales, y prueba de compilación/ejecución en clonado limpio.
- **Vídeo explicativo:** https://drive.google.com/file/d/1wr-P7_xeNTGJqhOTIOb9tvC0TYhO5cP2/view?usp=drive_link.
