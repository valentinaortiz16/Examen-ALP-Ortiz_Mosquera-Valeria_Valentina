/**
 * Representa a un estudiante con sus tres calificaciones.
 */
public class Estudiante {

    // Variante B asignada: promedio minimo de aprobacion = 12.
    // Cambie este valor segun la variante que le asigne el docente (A=11 ... H=18).
    public static final double LIMITE_APROBACION = 12.0;

    private String codigo;
    private String nombre;
    private int[] notas;

    public Estudiante(String codigo, String nombre, int[] notas) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.notas = notas;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public int[] getNotas() {
        return notas;
    }

    /** Promedio de las tres notas, sin division entera. */
    public double calcularPromedio() {
        int suma = 0;
        for (int i = 0; i < notas.length; i++) {
            suma += notas[i];
        }
        return suma / (double) notas.length;
    }

    public int obtenerNotaMaxima() {
        int max = notas[0];
        for (int i = 1; i < notas.length; i++) {
            if (notas[i] > max) {
                max = notas[i];
            }
        }
        return max;
    }

    public int obtenerNotaMinima() {
        int min = notas[0];
        for (int i = 1; i < notas.length; i++) {
            if (notas[i] < min) {
                min = notas[i];
            }
        }
        return min;
    }

    /** APROBADO si el promedio es mayor o igual al limite asignado. */
    public String obtenerEstado() {
        if (calcularPromedio() >= LIMITE_APROBACION) {
            return "APROBADO";
        }
        return "REPROBADO";
    }

    /** Linea con el formato del archivo: codigo;nombre;n1;n2;n3 */
    public String aLineaArchivo() {
        return codigo + ";" + nombre + ";" + notas[0] + ";" + notas[1] + ";" + notas[2];
    }

    @Override
    public String toString() {
        return String.format("%-8s %-28s %3d %3d %3d   Prom: %6.2f   Max: %2d  Min: %2d  %s",
                codigo, nombre, notas[0], notas[1], notas[2],
                calcularPromedio(), obtenerNotaMaxima(), obtenerNotaMinima(), obtenerEstado());
    }
}
