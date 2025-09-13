package programacion_III_tp3;

public class Main {
    public static void main(String[] args) {
        Curso curso = new Curso("Programación III", "Guiliano Espejo");

        for (int i = 1; i <= 48; i++) {
            curso.agregarEstudiante(new Estudiante("Alumno " + i, 18 + (i % 5), "Ing. en Sistemas"));
        }

        System.out.println(curso);
    }
}