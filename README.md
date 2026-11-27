# Sistema AulaLogic

**Universidad Técnica de Ambato – FISEI – Carrera de Ingeniería de Software**
Asignatura: Algoritmos y Lógica de Programación · Evaluación individual · Java

- **Estudiante:** Valeria Valentina Ortiz Mosquera
- **Nivel / paralelo:** Primero, paralelo B · Docente: José Caiza Caizabuano
- **Variante asignada:** B → promedio mínimo de aprobación = **12**
- **Fecha:** 27 de noviembre de 2026

## Descripción

Aplicación de consola que registra, consulta, procesa y almacena las calificaciones
(3 notas) de los estudiantes de una asignatura, y genera un reporte académico del curso.
Los registros se conservan en `datos/estudiantes.txt` y se recuperan automáticamente al iniciar.

## Estructura

```
E-ALP-Ortiz-Mosquera-Valeria-Valentina/
|-- README.md
|-- src/
|   |-- Main.java
|   |-- Estudiante.java
|   |-- GestionAcademica.java
|   `-- GestorArchivos.java
|-- datos/
|   `-- estudiantes.txt
|-- docs/
|   |-- Analisis.md
|   `-- CasosDePrueba.md
`-- evidencias/
    |-- Ejecucion1.png
    |-- Ejecucion2.png
    `-- Ejecucion.txt
```

## Cómo compilar y ejecutar

Desde la carpeta raíz del repositorio (importante: la ruta `datos/estudiantes.txt` es relativa):

```bash
javac -d out src/*.java
java -cp out Main
```

Si en la consola las tildes se ven como `?` o con símbolos raros (por ejemplo `Pérez`), ejecutar con UTF-8:

```bash
java -Dfile.encoding=UTF-8 -Dstdout.encoding=UTF-8 -cp out Main
```

En Windows, antes de ejecutar, usar `chcp 65001` en la consola.

## Clases

| Clase | Responsabilidad |
| --- | --- |
| `Estudiante` | Código, nombre y arreglo de 3 notas. Promedio, nota máxima, mínima y estado. |
| `GestionAcademica` | `ArrayList<Estudiante>`: registrar, validar código único, buscar, indicadores y ordenamiento. |
| `GestorArchivos` | Guardar y leer `estudiantes.txt` con `BufferedWriter`/`BufferedReader` y `try-catch`. |
| `Main` | Menú, lectura y validación de datos de entrada. |

## Variante

El límite está en la constante `Estudiante.LIMITE_APROBACION`.

| Variante | A | B | C | D | E | F | G | H |
| --- | --- | --- | --- | --- | --- | --- | --- | --- |
| Promedio mínimo | 11 | 12 | 13 | 14 | 15 | 16 | 17 | 18 |

Un promedio **igual** al límite se considera APROBADO (`>=`).

## Documentación

- [Análisis](docs/Analisis.md)
- [Casos de prueba](docs/CasosDePrueba.md)
- Evidencia de ejecución: [`Ejecucion1.png`](evidencias/Ejecucion1.png), [`Ejecucion2.png`](evidencias/Ejecucion2.png) y [`Ejecucion.txt`](evidencias/Ejecucion.txt)
