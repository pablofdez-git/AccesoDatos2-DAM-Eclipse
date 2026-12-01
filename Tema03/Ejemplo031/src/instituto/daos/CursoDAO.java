package instituto.daos;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.LinkedList;
import java.util.List;

import instituto.pojos.Curso;

public class CursoDAO {
	
	/*
	 * PARAMETROS DE CONEXIÓN CON EL SGBD Y LA BBDD
	 */
	private Connection conexion;
	private final String USUARIO = "aida";
	private final String PASSWORD = "1234";
	private final String HOSTNAME_PORT = "127.0.0.1:3306";
	private final String BD = "INSTITUTO";
	
	/*
     * CONSTRUCTOR
     */
    public CursoDAO() {
        conexion = conectar();
    }

    /*
     * METODOS CRUD
     */

    // Crear un nuevo curso y recuperar su ID_CURSO autogenerado
    public int create(Curso curso) {
        int idGenerado = -1;
        if (curso != null) {
            String sql = "INSERT INTO CURSOS (NOMBRE, TUTOR) VALUES (?, ?)";

            try (PreparedStatement sentencia = conexion.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                sentencia.setString(1, curso.getNombre());
                sentencia.setString(2, curso.getTutor());
                sentencia.executeUpdate();

                try (ResultSet rsKeys = sentencia.getGeneratedKeys()) {
                    if (rsKeys.next()) {
                        idGenerado = rsKeys.getInt(1);
                        curso.setIdCurso(idGenerado);
                    }
                }
            } catch (SQLException ex) {
                System.out.println("Error al insertar un nuevo curso.");
            }
        }
        return idGenerado;
    }

    // Leer un curso por su ID_CURSO
    public Curso read(int idCurso) {
        Curso curso = null;
        String sql = "SELECT * FROM CURSOS WHERE ID_CURSO = ?";

        try (PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setInt(1, idCurso);

            try (ResultSet rs = sentencia.executeQuery()) {
                if (rs.next()) {
                    int id = rs.getInt("ID_CURSO");
                    String nombre = rs.getString("NOMBRE");
                    String tutor = rs.getString("TUTOR");

                    curso = new Curso(id, nombre, tutor);
                }
            }
        } catch (SQLException ex) {
            System.out.println("Error al consultar un curso.");
        }

        return curso;
    }

    // Actualizar datos de un curso
    public void update(Curso curso) {
        if (curso != null) {
            String sql = "UPDATE CURSOS SET NOMBRE = ?, TUTOR = ? WHERE ID_CURSO = ?";

            try (PreparedStatement sentencia = conexion.prepareStatement(sql)) {
                sentencia.setString(1, curso.getNombre());
                sentencia.setString(2, curso.getTutor());
                sentencia.setInt(3, curso.getIdCurso());

                sentencia.executeUpdate();
            } catch (SQLException ex) {
                System.out.println("Error al actualizar un curso.");
            }
        }
    }

    // Eliminar un curso por su ID_CURSO
    public void delete(int idCurso) {
        String sql = "DELETE FROM CURSOS WHERE ID_CURSO = ?";

        try (PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setInt(1, idCurso);
            sentencia.executeUpdate();
        } catch (SQLException ex) {
            System.out.println("Error al eliminar un curso.");
        }
    }

    // Listar todos los cursos del sistema
    public List<Curso> listTodosCursos() {
        List<Curso> listaTodosCursos = new LinkedList<>();
        String sql = "SELECT * FROM CURSOS";

        try (Statement sentencia = conexion.createStatement();
             ResultSet rs = sentencia.executeQuery(sql)) {

            while (rs.next()) {
                int id = rs.getInt("ID_CURSO");
                String nombre = rs.getString("NOMBRE");
                String tutor = rs.getString("TUTOR");

                listaTodosCursos.add(new Curso(id, nombre, tutor));
            }
        } catch (SQLException ex) {
            System.out.println("Error al consultar la lista de cursos.");
        }

        return listaTodosCursos;
    }

    /*
     * METODOS PRIVADOS / GESTION DE CONEXION
     */
    private Connection conectar() {
        Connection con = null;
        String url = "jdbc:mysql://" + HOSTNAME_PORT + "/" + BD + "?useUnicode=true&characterEncoding=UTF-8";
        try {
            con = DriverManager.getConnection(url, USUARIO, PASSWORD);
        } catch (SQLException ex) {
            System.out.println("Error al conectar al SGBD.");
        }
        return con;
    }

    public void cerrarConexion() {
        if (conexion != null) {
            try {
                conexion.close();
                conexion = null;
            } catch (SQLException ex) {
                System.out.println("Error al cerrar la conexión.");
            }
        }
    }

}
