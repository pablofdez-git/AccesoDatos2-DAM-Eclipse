package instituto.utilities;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import instituto.daos.CursoDAO;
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

    public static void cerrarRecursos() {
        cursoDao.cerrarConexion();
    }

    /*
     * METODOS PRIVADOS
     */
    private static boolean cursoExiste(int idCurso) {
        return cursoDao.read(idCurso) != null;
    }

}
