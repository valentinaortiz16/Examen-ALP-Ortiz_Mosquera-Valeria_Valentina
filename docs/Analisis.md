# Análisis del problema – Sistema AulaLogic

**Estudiante:** Valeria Valentina Ortiz Mosquera · **Variante:** B (límite de aprobación = 12) · **Fecha:** 27 de noviembre de 2026

## 1. Entrada, proceso y salida

| Entrada | Proceso | Salida |
| --- | --- | --- |
| Opción del menú (1–6) | Selección con `switch` dentro de un `do-while` | Ejecución de la opción elegida |
| Código, nombre y 3 notas | Validación (vacío, `;`, repetido, rango 0–20) y registro en el `ArrayList` | Mensaje de registro correcto con promedio y estado |
| Código a buscar | Recorrido de la lista comparando códigos | Datos del estudiante o mensaje "no existe" |
| (Reporte) | Contadores, acumuladores, máximo, mínimo, ordenamiento | Indicadores del curso |
| Archivo `estudiantes.txt` | Lectura y conversión de texto a objetos | Lista en memoria |
| Lista en memoria | Escritura completa del archivo | `estudiantes.txt` actualizado |

## 2. Variables y estructuras de datos

| Elemento | Tipo | Uso |
| --- | --- | --- |
| `codigo`, `nombre` | `String` | Identificación del estudiante |
| `notas` | `int[3]` | Las tres calificaciones |
| `estudiantes` | `ArrayList<Estudiante>` | Todos los registros |
| `LIMITE_APROBACION` | `double` (constante) | Límite según la variante (B = 12) |
| `suma`, `contador` | `int` / `double` | Acumulador y contador |

## 3. Reglas de negocio

- Código único (sin distinguir mayúsculas ni espacios laterales), no vacío y sin `;`.
- Nombre no vacío y sin `;`.
- Cada nota es un entero entre 0 y 20; si es incorrecta se solicita de nuevo.
- Promedio = (n1 + n2 + n3) / 3.0 (división real, no entera).
- Estado: `APROBADO` si promedio ≥ límite; `REPROBADO` en caso contrario.
- Reporte con lista vacía: mensaje informativo, sin dividir entre cero.
- Empate en máximo o mínimo: se muestra el primero registrado.

## 4. Diseño de clases

```
Main ──usa──> GestionAcademica ──contiene──> ArrayList<Estudiante>
  │
  └────usa──> GestorArchivos ──lee/escribe──> datos/estudiantes.txt
```

`Estudiante`
- Atributos: `private String codigo`, `private String nombre`, `private int[] notas`
- Métodos: `calcularPromedio()`, `obtenerNotaMaxima()`, `obtenerNotaMinima()`, `obtenerEstado()`

`GestionAcademica`
- `registrar`, `existeCodigo`, `buscarPorCodigo`
- `contarAprobados`, `contarReprobados`, `promedioGeneral`, `porcentajeAprobados`
- `mejorPromedio`, `peorPromedio`, `inferioresAlPromedioGeneral`, `ordenadosPorPromedio`

`GestorArchivos`
- `guardar(ArrayList<Estudiante>)`: reescribe todo el archivo.
- `leer()`: devuelve `ArrayList<Estudiante>`; archivo inexistente → lista vacía; líneas inválidas o con código repetido se omiten con aviso.

## 5. Algoritmos principales (pseudocódigo)

**Registro con código único**
```
repetir
    leer codigo
    si vacio o contiene ";"        -> error
    sino si existeCodigo(codigo)   -> error "ya registrado"
    sino salir
leer nombre (validar vacío y ";")
para i = 1 hasta 3
    repetir leer nota hasta que 0 <= nota <= 20
crear Estudiante y agregarlo a la lista
```

**Promedio general (evitando división entre cero)**
```
si lista vacía  -> devolver 0
suma = 0
para cada estudiante: suma = suma + promedio
devolver suma / total
```

**Orden de mayor a menor (selección)**
```
copia = copia de la lista
para i = 0 hasta n-2
    posMayor = i
    para j = i+1 hasta n-1
        si promedio(j) > promedio(posMayor): posMayor = j
    intercambiar copia[i] con copia[posMayor]
```

## 6. Formato del archivo

Una línea por estudiante: `codigo;nombre;nota1;nota2;nota3`

```
E001;Maria Mosquera;15;18;12
```

Al leer: `split(";")` → 5 partes → `Integer.parseInt` de las notas dentro de `try-catch`.

## 7. Prueba de escritorio (variante B, límite 12)

| Estudiante | Notas | Suma | Promedio (suma/3.0) | Máx | Mín | Estado |
| --- | --- | --- | --- | --- | --- | --- |
| E001 Maria Mosquera | 15, 18, 12 | 45 | 15.00 | 18 | 12 | APROBADO |
| E002 Francisco Mora | 8, 10, 12 | 30 | 10.00 | 12 | 8 | REPROBADO |
| E003 Amaia Cusme | 20, 18, 19 | 57 | 19.00 | 20 | 18 | APROBADO |
| E004 Fiorella Mosquera | 10, 12, 14 | 36 | **12.00** | 14 | 10 | APROBADO (igual al límite) |
| E005 Pamela Bolaños | 5, 9, 11 | 25 | 8.33 | 11 | 5 | REPROBADO |

Promedio general = (15 + 10 + 19 + 12 + 8.33) / 5 = 12.87 · Aprobados 3 de 5 = 60 %.
Inferiores al promedio general: Francisco Mora, Fiorella Mosquera, Pamela Bolaños.
