package programacion_III_tp3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Curso {
    private String nombre;
    private List<Estudiante> listaEstudiantes;
    private String profesor;

    public Curso(String nombre, String profesor) {
        this.nombre = nombre;
        this.profesor = profesor;
        this.listaEstudiantes = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public String getProfesor() {
        return profesor;
    }

    public List<Estudiante> getListaEstudiantes() {
        return Collections.unmodifiableList(listaEstudiantes);
    }

    public void agregarEstudiante(Estudiante e) {
        if (e != null) listaEstudiantes.add(e);
    }

    @Override
    public String toString() {
        return "Curso: " + nombre + "\n" +
                "Profesor: " + profesor + "\n" +
                "Cantidad de estudiantes: " + listaEstudiantes.size();
    }
}
