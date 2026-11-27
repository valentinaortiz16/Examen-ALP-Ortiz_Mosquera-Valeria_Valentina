import java.util.ArrayList;

/**
 * Administra los estudiantes y calcula los indicadores del curso.
 */
public class GestionAcademica {

    private ArrayList<Estudiante> estudiantes;

    public GestionAcademica() {
        estudiantes = new ArrayList<>();
    }

    public ArrayList<Estudiante> getEstudiantes() {
        return estudiantes;
    }

    public void setEstudiantes(ArrayList<Estudiante> lista) {
        estudiantes = lista;
    }

    public int total() {
        return estudiantes.size();
    }

    /** Un codigo se considera repetido sin importar mayusculas ni espacios laterales. */
    public boolean existeCodigo(String codigo) {
        return buscarPorCodigo(codigo) != null;
    }

    /** Registra al estudiante solo si el codigo no existe. */
    public boolean registrar(Estudiante e) {
        if (existeCodigo(e.getCodigo())) {
            return false;
        }
        estudiantes.add(e);
        return true;
    }

    /** Devuelve el estudiante o null si no existe. */
    public Estudiante buscarPorCodigo(String codigo) {
        String buscado = codigo.trim();
        for (Estudiante e : estudiantes) {
            if (e.getCodigo().equalsIgnoreCase(buscado)) {
                return e;
            }
        }
        return null;
    }

    public int contarAprobados() {
        int contador = 0;
        for (Estudiante e : estudiantes) {
            if (e.obtenerEstado().equals("APROBADO")) {
                contador++;
            }
        }
        return contador;
    }

    public int contarReprobados() {
        return total() - contarAprobados();
    }

    /** Promedio general del curso; 0 si no hay estudiantes (evita dividir entre cero). */
    public double promedioGeneral() {
        if (estudiantes.isEmpty()) {
            return 0;
        }
        double suma = 0;
        for (Estudiante e : estudiantes) {
            suma += e.calcularPromedio();
        }
        return suma / estudiantes.size();
    }

    public double porcentajeAprobados() {
        if (estudiantes.isEmpty()) {
            return 0;
        }
        return contarAprobados() * 100.0 / estudiantes.size();
    }

    /** En caso de empate se devuelve el primero registrado. */
    public Estudiante mejorPromedio() {
        if (estudiantes.isEmpty()) {
            return null;
        }
        Estudiante mejor = estudiantes.get(0);
        for (Estudiante e : estudiantes) {
            if (e.calcularPromedio() > mejor.calcularPromedio()) {
                mejor = e;
            }
        }
        return mejor;
    }

    public Estudiante peorPromedio() {
        if (estudiantes.isEmpty()) {
            return null;
        }
        Estudiante peor = estudiantes.get(0);
        for (Estudiante e : estudiantes) {
            if (e.calcularPromedio() < peor.calcularPromedio()) {
                peor = e;
            }
        }
        return peor;
    }

    public ArrayList<Estudiante> inferioresAlPromedioGeneral() {
        ArrayList<Estudiante> resultado = new ArrayList<>();
        double general = promedioGeneral();
        for (Estudiante e : estudiantes) {
            if (e.calcularPromedio() < general) {
                resultado.add(e);
            }
        }
        return resultado;
    }

    /** Copia de la lista ordenada de mayor a menor promedio (ordenamiento por seleccion). */
    public ArrayList<Estudiante> ordenadosPorPromedio() {
        ArrayList<Estudiante> copia = new ArrayList<>(estudiantes);
        for (int i = 0; i < copia.size() - 1; i++) {
            int posMayor = i;
            for (int j = i + 1; j < copia.size(); j++) {
                if (copia.get(j).calcularPromedio() > copia.get(posMayor).calcularPromedio()) {
                    posMayor = j;
                }
            }
            Estudiante temporal = copia.get(i);
            copia.set(i, copia.get(posMayor));
            copia.set(posMayor, temporal);
        }
        return copia;
    }
}
