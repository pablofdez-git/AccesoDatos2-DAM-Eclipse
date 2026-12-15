package instituto;

import instituto.utilities.AlumnoUtilities;
import instituto.utilities.CursoUtilities;

public class _Principal {

	public static void main(String[] args) {
		
		// Listar todos los cursos
        CursoUtilities.listaTodosCursos();

        // Listar todos los alumnos
        AlumnoUtilities.listaTodosAlumnos();

        // Crear un nuevo curso
        // CursoUtilities.crearNuevoCurso();

        // Crear un nuevo alumno (validando curso y admitiendo nota media en blanco -> NULL)
        // AlumnoUtilities.crearNuevoAlumno();

        // Listar alumnos de un curso
        // AlumnoUtilities.listaAlumnosPorCurso();

        // Listar alumnos que superan una nota de corte
        // AlumnoUtilities.listaAlumnosNotaSuperior();

        // Cambiar todos los alumnos de un curso a otro
        // AlumnoUtilities.cambiarAlumnosDeCurso();

        // Eliminar un alumno por su NUM
        // AlumnoUtilities.eliminarAlumno();
        
        // Crear un curso con alumnos - ejemplo de transacción completa
        // CursoUtilities.crearCursoConAlumnosAutomatico();
        
        // Introducir alumnos desde un CSV - lotes
        AlumnoUtilities.importarAlumnosCSV("alumnos_lote_error.csv");
        

	}

}
