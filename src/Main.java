import java.util.ArrayList;
import java.util.Scanner;

/**
 * Sistema AulaLogic: menu principal por consola.
 */
public class Main {

    private static final String RUTA_ARCHIVO = "datos/estudiantes.txt";

    private static Scanner sc = new Scanner(System.in);
    private static GestionAcademica gestion = new GestionAcademica();
    private static GestorArchivos archivos = new GestorArchivos(RUTA_ARCHIVO);

    public static void main(String[] args) {
        gestion.setEstudiantes(archivos.leer());
        System.out.println("Estudiantes recuperados: " + gestion.total());

        int opcion;
        do {
            mostrarMenu();
            opcion = leerOpcion();
            switch (opcion) {
                case 1:
                    registrarEstudiante();
                    break;
                case 2:
                    listarEstudiantes();
                    break;
                case 3:
                    buscarEstudiante();
                    break;
                case 4:
                    generarReporte();
                    break;
                case 5:
                    guardarRegistros();
                    break;
                case 6:
                    guardarRegistros();
                    System.out.println("Hasta pronto.");
                    break;
                default:
                    System.out.println("Opcion invalida. Ingrese un numero del 1 al 6.");
            }
        } while (opcion != 6);
    }

    private static void mostrarMenu() {
        System.out.println();
        System.out.println("=====================================");
        System.out.println("        SISTEMA AULALOGIC");
        System.out.println("=====================================");
        System.out.println("1. Registrar estudiante");
        System.out.println("2. Listar estudiantes");
        System.out.println("3. Buscar estudiante");
        System.out.println("4. Generar reporte academico");
        System.out.println("5. Guardar registros");
        System.out.println("6. Salir");
        System.out.println("=====================================");
    }

    /** Lee una linea; si ya no hay entrada, guarda y termina el programa limpiamente. */
    private static String leerLinea(String mensaje) {
        System.out.print(mensaje);
        if (!sc.hasNextLine()) {
            System.out.println();
            guardarRegistros();
            System.exit(0);
        }
        return sc.nextLine();
    }

    private static int leerOpcion() {
        String texto = leerLinea("Seleccione una opcion: ").trim();
        try {
            return Integer.parseInt(texto);
        } catch (NumberFormatException ex) {
            return -1;
        }
    }

    private static void registrarEstudiante() {
        System.out.println("--- Registro de estudiante ---");

        String codigo;
        while (true) {
            codigo = leerLinea("Codigo: ").trim();
            if (codigo.isEmpty() || codigo.contains(";")) {
                System.out.println("El codigo no puede estar vacio ni contener ';'.");
            } else if (gestion.existeCodigo(codigo)) {
                System.out.println("Ese codigo ya esta registrado. Ingrese otro.");
            } else {
                break;
            }
        }

        String nombre;
        while (true) {
            nombre = leerLinea("Nombre completo: ").trim();
            if (nombre.isEmpty() || nombre.contains(";")) {
                System.out.println("El nombre no puede estar vacio ni contener ';'.");
            } else {
                break;
            }
        }

        int[] notas = new int[3];
        for (int i = 0; i < notas.length; i++) {
            notas[i] = leerNota(i + 1);
        }

        Estudiante nuevo = new Estudiante(codigo, nombre, notas);
        if (gestion.registrar(nuevo)) {
            System.out.println("Estudiante registrado correctamente.");
            System.out.printf("Promedio: %.2f - Estado: %s%n", nuevo.calcularPromedio(), nuevo.obtenerEstado());
        } else {
            System.out.println("No se pudo registrar: codigo repetido.");
        }
    }

    private static int leerNota(int numero) {
        while (true) {
            String texto = leerLinea("Calificacion " + numero + " (0-20): ").trim();
            try {
                int nota = Integer.parseInt(texto);
                if (nota >= 0 && nota <= 20) {
                    return nota;
                }
                System.out.println("La calificacion debe estar entre 0 y 20.");
            } catch (NumberFormatException ex) {
                System.out.println("Ingrese un numero entero valido.");
            }
        }
    }

    private static void listarEstudiantes() {
        System.out.println("--- Listado de estudiantes ---");
        if (gestion.total() == 0) {
            System.out.println("No hay estudiantes registrados.");
            return;
        }
        for (Estudiante e : gestion.getEstudiantes()) {
            System.out.println(e);
        }
    }

    private static void buscarEstudiante() {
        System.out.println("--- Busqueda de estudiante ---");
        String codigo = leerLinea("Codigo a buscar: ").trim();
        Estudiante e = gestion.buscarPorCodigo(codigo);
        if (e == null) {
            System.out.println("No existe un estudiante con el codigo " + codigo + ".");
            return;
        }
        int[] n = e.getNotas();
        System.out.println("Codigo: " + e.getCodigo());
        System.out.println("Nombre: " + e.getNombre());
        System.out.println("Calificaciones: " + n[0] + ", " + n[1] + ", " + n[2]);
        System.out.printf("Promedio: %.2f%n", e.calcularPromedio());
        System.out.println("Nota maxima: " + e.obtenerNotaMaxima());
        System.out.println("Nota minima: " + e.obtenerNotaMinima());
        System.out.println("Estado: " + e.obtenerEstado());
    }

    private static void generarReporte() {
        System.out.println("--- Reporte academico ---");
        if (gestion.total() == 0) {
            System.out.println("No hay estudiantes registrados. No se puede generar el reporte.");
            return;
        }
        System.out.println("Limite de aprobacion: " + Estudiante.LIMITE_APROBACION);
        System.out.println("Total de estudiantes: " + gestion.total());
        System.out.println("Aprobados: " + gestion.contarAprobados());
        System.out.println("Reprobados: " + gestion.contarReprobados());
        System.out.printf("Promedio general del curso: %.2f%n", gestion.promedioGeneral());
        System.out.printf("Porcentaje de aprobados: %.2f%%%n", gestion.porcentajeAprobados());

        Estudiante mejor = gestion.mejorPromedio();
        Estudiante peor = gestion.peorPromedio();
        System.out.printf("Promedio mas alto: %s (%.2f)%n", mejor.getNombre(), mejor.calcularPromedio());
        System.out.printf("Promedio mas bajo: %s (%.2f)%n", peor.getNombre(), peor.calcularPromedio());

        System.out.println("Estudiantes con promedio inferior al general:");
        ArrayList<Estudiante> inferiores = gestion.inferioresAlPromedioGeneral();
        if (inferiores.isEmpty()) {
            System.out.println("  (ninguno)");
        }
        for (Estudiante e : inferiores) {
            System.out.printf("  %s - %s (%.2f)%n", e.getCodigo(), e.getNombre(), e.calcularPromedio());
        }

        System.out.println("Listado de mayor a menor promedio:");
        int puesto = 1;
        for (Estudiante e : gestion.ordenadosPorPromedio()) {
            System.out.printf("  %d. %s - %s (%.2f)%n", puesto, e.getCodigo(), e.getNombre(), e.calcularPromedio());
            puesto++;
        }
    }

    private static void guardarRegistros() {
        if (archivos.guardar(gestion.getEstudiantes())) {
            System.out.println("Registros guardados en " + RUTA_ARCHIVO + " (" + gestion.total() + ").");
        }
    }
}
