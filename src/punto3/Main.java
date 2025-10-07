/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package punto3;

/**
 *
 * @author marti
 */
public class Main {
    public static void main(String[] args) {
        Universidad uni = new Universidad("Universidad Nacional");

        // Crear profesores
        Profesor p1 = new Profesor("P01", "Ana Torres", "Matemática");
        Profesor p2 = new Profesor("P02", "Luis Gómez", "Informática");
        Profesor p3 = new Profesor("P03", "Clara Ruiz", "Física");

        // Crear cursos
        Curso c1 = new Curso("C101", "Álgebra");
        Curso c2 = new Curso("C102", "Programación");
        Curso c3 = new Curso("C103", "Mecánica");
        Curso c4 = new Curso("C104", "Estadística");
        Curso c5 = new Curso("C105", "Bases de Datos");

        // Agregar a universidad
        uni.agregarProfesor(p1);
        uni.agregarProfesor(p2);
        uni.agregarProfesor(p3);
        uni.agregarCurso(c1);
        uni.agregarCurso(c2);
        uni.agregarCurso(c3);
        uni.agregarCurso(c4);
        uni.agregarCurso(c5);

        // Asignar profesores
        uni.asignarProfesorACurso("C101", "P01");
        uni.asignarProfesorACurso("C102", "P02");
        uni.asignarProfesorACurso("C103", "P03");
        uni.asignarProfesorACurso("C104", "P01");
        uni.asignarProfesorACurso("C105", "P02");

        System.out.println("\n Cursos con sus profesores:");
        uni.listarCursos();

        System.out.println("\n Profesores con sus cursos:");
        uni.listarProfesores();

        System.out.println("\n Cambiar profesor de 'C104' a 'P03':");
        uni.asignarProfesorACurso("C104", "P03");

        System.out.println("\n Verificar sincronización:");
        uni.listarCursos();
        uni.listarProfesores();

        System.out.println("\n️ Eliminar curso 'C102':");
        uni.eliminarCurso("C102");
        uni.listarProfesores();

        System.out.println("\n️ Eliminar profesor 'P01':");
        uni.eliminarProfesor("P01");
        uni.listarCursos();

        System.out.println("\n Reporte de cantidad de cursos por profesor:");
        uni.reporteCantidadCursosPorProfesor();
    }

}
