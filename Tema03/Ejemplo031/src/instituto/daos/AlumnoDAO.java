package instituto.daos;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.sql.Date;
import java.util.LinkedList;
import java.util.ArrayList;
import java.util.List;

import instituto.pojos.Alumno;

public class AlumnoDAO {
	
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
    public AlumnoDAO() {
        conexion = conectar();
    }

    /*
     * METODOS CRUD
     */

    // Crear un nuevo alumno (clave NUM autoincremental) y recuperar el NUM generado
    public int create(Alumno alumno) {
        int numGenerado = -1;
        if (alumno != null) {
            String sql = "INSERT INTO ALUMNOS (NOMBRE, FNAC, MEDIA, ID_CURSO) VALUES (?, ?, ?, ?)";

            try (PreparedStatement sentencia = conexion.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                sentencia.setString(1, alumno.getNombre());
                sentencia.setDate(2, alumno.getFnac());
                if (alumno.getMedia() == null) {
                    sentencia.setNull(3, Types.DECIMAL);
                } else {
                    sentencia.setDouble(3, alumno.getMedia());
                }
                sentencia.setInt(4, alumno.getIdCurso());

                sentencia.executeUpdate();

                try (ResultSet rsKeys = sentencia.getGeneratedKeys()) {
                    if (rsKeys.next()) {
                        numGenerado = rsKeys.getInt(1);
                        alumno.setNum(numGenerado);
                    }
                }
            } catch (SQLException ex) {
                System.out.println("Error al insertar un nuevo alumno.");
            }
        }
        return numGenerado;
    }

    // Leer un alumno por su NUM
    public Alumno read(int num) {
        Alumno alumno = null;
        String sql = "SELECT * FROM ALUMNOS WHERE NUM = ?";

        try (PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setInt(1, num);

            try (ResultSet rs = sentencia.executeQuery()) {
                if (rs.next()) {
                    int numAlu = rs.getInt("NUM");
                    String nombre = rs.getString("NOMBRE");
                    Date fnac = rs.getDate("FNAC");
                    double mediaVal = rs.getDouble("MEDIA");
                    Double media = rs.wasNull() ? null : mediaVal;
                    int idCurso = rs.getInt("ID_CURSO");

                    alumno = new Alumno(numAlu, nombre, fnac, media, idCurso);
                }
            }
        } catch (SQLException ex) {
            System.out.println("Error al consultar un alumno.");
        }

        return alumno;
    }

    // Actualizar datos de un alumno
    public void update(Alumno alumno) {
        if (alumno != null) {
            String sql = "UPDATE ALUMNOS SET NOMBRE = ?, FNAC = ?, MEDIA = ?, ID_CURSO = ? WHERE NUM = ?";

            try (PreparedStatement sentencia = conexion.prepareStatement(sql)) {
                sentencia.setString(1, alumno.getNombre());
                sentencia.setDate(2, alumno.getFnac());
                if (alumno.getMedia() == null) {
                    sentencia.setNull(3, Types.DECIMAL);
                } else {
                    sentencia.setDouble(3, alumno.getMedia());
                }
                sentencia.setInt(4, alumno.getIdCurso());
                sentencia.setInt(5, alumno.getNum());

                sentencia.executeUpdate();
            } catch (SQLException ex) {
                System.out.println("Error al actualizar un alumno.");
            }
        }
    }

    // Eliminar un alumno por su NUM
    public void delete(int num) {
        String sql = "DELETE FROM ALUMNOS WHERE NUM = ?";

        try (PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setInt(1, num);
            sentencia.executeUpdate();
        } catch (SQLException ex) {
            System.out.println("Error al eliminar un alumno.");
        }
    }

    // Listar todos los alumnos del sistema
    public List<Alumno> listTodosAlumnos() {
        List<Alumno> listaTodosAlumnos = new LinkedList<>();
        String sql = "SELECT * FROM ALUMNOS";

        try (Statement sentencia = conexion.createStatement();
             ResultSet rs = sentencia.executeQuery(sql)) {

            while (rs.next()) {
                int numAlu = rs.getInt("NUM");
                String nombre = rs.getString("NOMBRE");
                Date fnac = rs.getDate("FNAC");
                double mediaVal = rs.getDouble("MEDIA");
                Double media = rs.wasNull() ? null : mediaVal;
                int idCurso = rs.getInt("ID_CURSO");

                listaTodosAlumnos.add(new Alumno(numAlu, nombre, fnac, media, idCurso));
            }
        } catch (SQLException ex) {
            System.out.println("Error al consultar la lista de alumnos.");
        }

        return listaTodosAlumnos;
    }

    // Listar alumnos de un curso concreto
    public List<Alumno> listAlumnosPorCurso(int idCurso) {
        List<Alumno> listaAlumnosCurso = new LinkedList<>();
        String sql = "SELECT * FROM ALUMNOS WHERE ID_CURSO = ?";

        try (PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setInt(1, idCurso);

            try (ResultSet rs = sentencia.executeQuery()) {
                while (rs.next()) {
                    int numAlu = rs.getInt("NUM");
                    String nombre = rs.getString("NOMBRE");
                    Date fnac = rs.getDate("FNAC");
                    double mediaVal = rs.getDouble("MEDIA");
                    Double media = rs.wasNull() ? null : mediaVal;
                    int curso = rs.getInt("ID_CURSO");

                    listaAlumnosCurso.add(new Alumno(numAlu, nombre, fnac, media, curso));
                }
            }
        } catch (SQLException ex) {
            System.out.println("Error al consultar los alumnos del curso.");
        }

        return listaAlumnosCurso;
    }

    // Listar alumnos con nota media superior a una nota de corte
    public List<Alumno> listAlumnosNotaSuperior(double notaCorte) {
        List<Alumno> lista = new LinkedList<>();
        String sql = "SELECT * FROM ALUMNOS WHERE MEDIA > ? ORDER BY MEDIA DESC";

        try (PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setDouble(1, notaCorte);

            try (ResultSet rs = sentencia.executeQuery()) {
                while (rs.next()) {
                    int numAlu = rs.getInt("NUM");
                    String nombre = rs.getString("NOMBRE");
                    Date fnac = rs.getDate("FNAC");
                    double media = rs.getDouble("MEDIA");
                    int curso = rs.getInt("ID_CURSO");

                    lista.add(new Alumno(numAlu, nombre, fnac, media, curso));
                }
            }
        } catch (SQLException ex) {
            System.out.println("Error al filtrar alumnos por nota media.");
        }

        return lista;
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
