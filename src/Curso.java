import java.util.ArrayList;
import java.util.List;

public class Curso {
    private String nombre;
    private List<Estudiante> listaDeEstudiantes;

    public Curso(String nombre) {
        this.nombre = nombre;
        this.listaDeEstudiantes = new ArrayList<>();
    }

    public void agregarEstudiante(Estudiante e) {
        listaDeEstudiantes.add(e);
    }
    public void removerEstudiante(Estudiante e) {
        listaDeEstudiantes.remove(e);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Curso: ").append(nombre).append("\n");
        sb.append("Cantidad de alumnos: ").append(listaDeEstudiantes.size()).append("\n");
        sb.append("Listado de Estudiantes:\n");

        for (Estudiante e : listaDeEstudiantes) {
            sb.append("   - ").append(e.toString()).append("\n");
        }
        return sb.toString();
    }

}
