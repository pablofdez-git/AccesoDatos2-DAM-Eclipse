package instituto.utilities;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import instituto.daos.AlumnoDAO;
import instituto.daos.CursoDAO;
import instituto.pojos.Alumno;

public class AlumnoUtilities {
	
	static Scanner sc = new Scanner(System.in);
    static AlumnoDAO alumnoDao = new AlumnoDAO();
    static CursoDAO cursoDao = new CursoDAO(); 			// Para validar la clave foránea ID_CURSO

    public static void listaTodosAlumnos() {
        List<Alumno> lista = new ArrayList<>(alumnoDao.listTodosAlumnos());

        if (lista.isEmpty()) {
            System.out.println("No hay alumnos registrados en el sistema.");
        } else {
            System.out.println(lista);
        }
    }

    public static void listaAlumnosPorCurso() {
        System.out.print("ID del curso: ");
        int idCurso = Integer.parseInt(sc.nextLine());

        if (!cursoExiste(idCurso)) {
            System.out.println("El curso indicado no existe en el sistema.");
            return;
        }

        List<Alumno> lista = new ArrayList<>(alumnoDao.listAlumnosPorCurso(idCurso));
        if (lista.isEmpty()) {
            System.out.println("No hay alumnos matriculados en el curso " + idCurso);
        } else {
            System.out.println(lista);
        }
    }


    public static void crearNuevoAlumno() {
        System.out.print("ID del curso: ");
        int idCurso = Integer.parseInt(sc.nextLine());

        while (!cursoExiste(idCurso)) {
            System.out.println("El curso seleccionado no existe.");
            System.out.print("ID del curso: ");
            idCurso = Integer.parseInt(sc.nextLine());
        }

        System.out.print("Nombre: ");
        String nombre = sc.nextLine();

        System.out.print("Fecha de nacimiento (AAAA-MM-DD): ");
        Date fnac = Date.valueOf(sc.nextLine());

        System.out.print("Nota media (deja en blanco si no tiene): ");
        String mediaStr = sc.nextLine().trim();
        Double media = mediaStr.isEmpty() ? null : Double.parseDouble(mediaStr.replace(',', '.'));

        Alumno a = new Alumno(nombre, fnac, media, idCurso);
        int numGenerado = alumnoDao.create(a);

        if (numGenerado != -1) {
            System.out.println("Alumno creado con NUM = " + numGenerado);
        }
    }

    public static void cambiarAlumnosDeCurso() {
        System.out.print("Curso actual (ID_CURSO): ");
        int cursoOrigen = Integer.parseInt(sc.nextLine());

        System.out.print("Curso de destino (ID_CURSO): ");
        int cursoDestino = Integer.parseInt(sc.nextLine());

        if (cursoExiste(cursoOrigen) && cursoExiste(cursoDestino)) {
            List<Alumno> lista = alumnoDao.listAlumnosPorCurso(cursoOrigen);
            for (Alumno a : lista) {
                a.setIdCurso(cursoDestino);
                alumnoDao.update(a);
            }
            System.out.println("Alumnos trasladados correctamente.");
        } else {
            System.out.println("Alguno de los cursos indicados no está registrado en el sistema.");
        }
    }

    public static void eliminarAlumno() {
        System.out.print("Número del alumno a eliminar (NUM): ");
        int num = Integer.parseInt(sc.nextLine());

        if (alumnoExiste(num)) {
            alumnoDao.delete(num);
            System.out.println("Alumno eliminado correctamente.");
        } else {
            System.out.println("El número de alumno introducido no existe en el sistema.");
        }
    }
    
    public static void importarAlumnosCSV(String rutaArchivo) {
        List<Alumno> listaAlumnos = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {
            String linea = br.readLine(); 		// Saltar la primera línea (cabecera: NUM;NOMBRE;FNAC;MEDIA;ID_CURSO)

            while ((linea = br.readLine()) != null) {
                if (linea.trim().isEmpty()) {
                    continue; 					// Ignorar posibles líneas en blanco al final del archivo
                }

                String[] campos = linea.split(";");

                int num = Integer.parseInt(campos[0].trim());
                String nombre = campos[1].trim();
                Date fnac = Date.valueOf(campos[2].trim());
                Double media = campos[3].trim().isEmpty() ? null : Double.parseDouble(campos[3].trim());
                int idCurso = Integer.parseInt(campos[4].trim());

                listaAlumnos.add(new Alumno(num, nombre, fnac, media, idCurso));
            }

            // Pasar la lista completa al DAO para que ejecute el lote
            alumnoDao.insertarAlumnosLote(listaAlumnos);

        } catch (IOException e) {
            System.err.println("No se pudo leer el archivo CSV (" + rutaArchivo + "): " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.err.println("Error de formato en los datos del CSV (revisa fechas o números): " + e.getMessage());
        }
    }

    /*
     * METODOS PRIVADOS
     */
    private static boolean alumnoExiste(int num) {
        return alumnoDao.read(num) != null;
    }

    private static boolean cursoExiste(int idCurso) {
        return cursoDao.read(idCurso) != null;
    }

}
