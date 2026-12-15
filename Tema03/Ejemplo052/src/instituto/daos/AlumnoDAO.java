package instituto.daos;

import java.sql.BatchUpdateException;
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

import conexion.ConexionBD;
import instituto.pojos.Alumno;

public class AlumnoDAO {

    /*
     * METODOS CRUD
     */

    // Crear un nuevo alumno (clave NUM autoincremental) y recuperar el NUM generado
    public int create(Alumno alumno) {
        int numGenerado = -1;
        if (alumno != null) {
            String sql = "INSERT INTO ALUMNOS (NOMBRE, FNAC, MEDIA, ID_CURSO) VALUES (?, ?, ?, ?)";
            Connection con = ConexionBD.getInstanciaConexion().getConexion();
            

            try (PreparedStatement sentencia = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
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
        Connection con = ConexionBD.getInstanciaConexion().getConexion();

        try (PreparedStatement sentencia = con.prepareStatement(sql)) {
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
            Connection con = ConexionBD.getInstanciaConexion().getConexion();

            try (PreparedStatement sentencia = con.prepareStatement(sql)) {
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
        Connection con = ConexionBD.getInstanciaConexion().getConexion();
        
        try (PreparedStatement sentencia = con.prepareStatement(sql)) {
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
        Connection con = ConexionBD.getInstanciaConexion().getConexion();

        try (Statement sentencia = con.createStatement();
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
        Connection con = ConexionBD.getInstanciaConexion().getConexion();

        try (PreparedStatement sentencia = con.prepareStatement(sql)) {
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
        Connection con = ConexionBD.getInstanciaConexion().getConexion();

        try (PreparedStatement sentencia = con.prepareStatement(sql)) {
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
    
    // Insertar un lote de alumnos
    public void insertarAlumnosLote(List<Alumno> alumnos) {
        if (alumnos == null || alumnos.isEmpty()) {
            System.out.println("La lista de alumnos está vacía. No hay nada que insertar.");
            return;
        }

        String sql = "INSERT INTO ALUMNOS (NUM, NOMBRE, FNAC, MEDIA, ID_CURSO) VALUES (?, ?, ?, ?, ?)";
        Connection con = ConexionBD.getInstanciaConexion().getConexion();

        try {
            con.setAutoCommit(false); 		// 1. Iniciar transacción para que el lote sea atómico

            try (PreparedStatement ps = con.prepareStatement(sql)) {
                for (Alumno al : alumnos) {
                    ps.setInt(1, al.getNum());
                    ps.setString(2, al.getNombre());
                    ps.setDate(3, al.getFnac());

                    if (al.getMedia() == null) {
                        ps.setNull(4, java.sql.Types.DECIMAL);
                    } else {
                        ps.setDouble(4, al.getMedia());
                    }

                    ps.setInt(5, al.getIdCurso());
                    ps.addBatch(); 							// 2. Acumular la sentencia en el paquete local
                }

                int[] resultados = ps.executeBatch(); 		// 3. Enviar todo el lote a MySQL de una vez. Devuelve un array con las filas afectadas
                con.commit(); 								// 4. Confirmar todos los cambios
                System.out.println("Lote procesado con éxito: " + resultados.length + " alumnos insertados.");
            }

        } catch (BatchUpdateException bue) {				// Excepción especifica para fallos ocurridos durante la ejecución del Batch
            System.err.println("Error en una de las filas del lote (ROLLBACK): " + bue.getMessage());
            try {
                if (con != null) {
                    con.rollback();
                }
            } catch (SQLException ex) {
                System.err.println("Error al ejecutar el rollback: " + ex.getMessage());
            }
        } catch (SQLException e) {
            System.err.println("Error SQL al procesar el lote (ROLLBACK): " + e.getMessage());
            try {
                if (con != null) {
                    con.rollback();
                }
            } catch (SQLException ex) {
                System.err.println("Error al ejecutar el rollback: " + ex.getMessage());
            }
        } finally {
            try {
                if (con != null) {
                    con.setAutoCommit(true); 		// 5. Restaurar el modo por defecto
                }
            } catch (SQLException ex) {
                System.err.println("Error al restaurar autoCommit: " + ex.getMessage());
            }
        }
    }

}
