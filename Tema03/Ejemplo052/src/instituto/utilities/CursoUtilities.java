package instituto.utilities;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import instituto.daos.CursoDAO;
import instituto.pojos.Alumno;
import instituto.pojos.Curso;

public class CursoUtilities {
	
	static Scanner sc = new Scanner(System.in);
    static CursoDAO cursoDao = new CursoDAO();

    public static void listaTodosCursos() {
        List<Curso> lista = new ArrayList<>(cursoDao.listTodosCursos());

        if (lista.isEmpty()) {
            System.out.println("No hay cursos registrados en el sistema.");
        } else {
            System.out.println(lista);
        }
    }

    public static void crearNuevoCurso() {
        System.out.print("Nombre del curso: ");
        String nombre = sc.nextLine();

        System.out.print("Tutor del curso: ");
        String tutor = sc.nextLine();

        Curso c = new Curso(nombre, tutor);
        int idGenerado = cursoDao.create(c);

        if (idGenerado != -1) {
            System.out.println("Curso creado correctamente con ID_CURSO = " + idGenerado);
        }
    }

    public static void actualizarTutorCurso() {
        System.out.print("Identificador del curso (ID_CURSO): ");
        int idCurso = Integer.parseInt(sc.nextLine());

        if (cursoExiste(idCurso)) {
            Curso c = cursoDao.read(idCurso);

            System.out.print("Nuevo tutor: ");
            String nuevoTutor = sc.nextLine();
            c.setTutor(nuevoTutor);

            cursoDao.update(c);
            System.out.println("Curso actualizado correctamente.");
        } else {
            System.out.println("El identificador de curso no se encuentra registrado en el sistema.");
        }
    }
    
    
    public static void crearCursoConAlumnosAutomatico() {
        // 1. Datos del curso de prueba
        Curso nuevoCurso = new Curso("3A", "Elena Gómez");

        // 2. Lista predefinida de alumnos (el id_curso va a 0; el DAO le asignará el generado)
        List<Alumno> alumnosGrupo = new ArrayList<>();
        alumnosGrupo.add(new Alumno(101, "Lucía Fernández", Date.valueOf("2004-03-15"), 8.75, 0));
        alumnosGrupo.add(new Alumno(102, "Marcos Ruiz", Date.valueOf("2003-11-22"), 6.50, 0));
        alumnosGrupo.add(new Alumno(103, "Sara Navarro", Date.valueOf("2005-01-09"), null, 0));
        
        // Descomentar esta línea para forzar el fallo en el 4º alumno y comprobar el ROLLBACK:
        // alumnosGrupo.add(new Alumno(104, null, Date.valueOf("2004-07-30"), 7.20, 0));					// El setter de nombre en el POJO protege
        alumnosGrupo.add(new Alumno(101, "Alumno Duplicado", Date.valueOf("2004-07-30"), 7.20, 0));			// PK identica falla

        // 3. Ejecutar la transacción
        cursoDao.crearCursoConAlumnos(nuevoCurso, alumnosGrupo);
    }

    /*
     * METODOS PRIVADOS
     */
    private static boolean cursoExiste(int idCurso) {
        return cursoDao.read(idCurso) != null;
    }

}
