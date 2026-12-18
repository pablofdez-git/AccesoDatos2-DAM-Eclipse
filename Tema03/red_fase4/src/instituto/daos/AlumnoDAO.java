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

import conexion.ConexionBD;
import instituto.pojos.Alumno;

public class AlumnoDAO {

    /*
     * METODOS CRUD
     */

    // Crear un nuevo alumno
    public void create(Alumno alumno) {
    	if (alumno != null) {
            String sql = "INSERT INTO ALUMNOS (NUM, NOMBRE, FNAC, MEDIA, ID_CURSO) VALUES (?, ?, ?, ?, ?)";
            Connection con = ConexionBD.getInstanciaConexion().getConexion();

            try (PreparedStatement sentencia = con.prepareStatement(sql)) {
                sentencia.setInt(1, alumno.getNum());
                sentencia.setString(2, alumno.getNombre());
                sentencia.setDate(3, alumno.getFnac());
                if (alumno.getMedia() == null) {
                    sentencia.setNull(4, Types.DECIMAL);
                } else {
                    sentencia.setDouble(4, alumno.getMedia());
                }
                sentencia.setInt(5, alumno.getIdCurso());
                
                sentencia.executeUpdate();

            } catch (SQLException ex) {
            	System.out.println("Error al crear un alumno.");
            }
        }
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

 // Adaptación del método delete(int num) en AlumnoDAO.java para controlar el error 1142
    public void delete(int num) {
	    String sql = "DELETE FROM ALUMNOS WHERE NUM = ?";
	    Connection con = ConexionBD.getInstanciaConexion().getConexion();
	    try (PreparedStatement sentencia = con.prepareStatement(sql)) {
		    sentencia.setInt(1, num);
		    sentencia.executeUpdate();
	    } catch (SQLException ex) {
	    // El código 1142 de MySQL indica explícitamente falta de privilegios (GRANT)
	    if (ex.getErrorCode() == 1142) {
		    System.err.println("[SEGURIDAD] Acceso denegado: el usuario configurado en "
		    + "db.properties no tiene permiso DELETE sobre la tabla ALUMNOS.");
	    } else {
	    	System.err.println("[ERROR SQL] " + ex.getErrorCode() + ": " + ex.getMessage());
	    }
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
    
    public void matricularAlumnoConcurrente(Alumno alumno) {
    	// Cláusula FOR UPDATE: bloquea la fila del curso hasta el commit() o rollback()
    	String sqlLeerBloquear = "SELECT PLAZAS_LIBRES FROM CURSOS WHERE ID_CURSO = ? FOR UPDATE";
    	String sqlInsertar = "INSERT INTO ALUMNOS (NUM, NOMBRE, FNAC, MEDIA, ID_CURSO) "
    	+ "VALUES (?, ?, ?, ?, ?)";
    	String sqlActualizarPlazas = "UPDATE CURSOS SET PLAZAS_LIBRES = "
    	+ "PLAZAS_LIBRES - 1 WHERE ID_CURSO = ?";
    	Connection con = ConexionBD.getInstanciaConexion().getConexion();
    	try {
    		// 1. Desactivar autoCommit es OBLIGATORIO para que el bloqueo FOR UPDATE se mantenga
    		con.setAutoCommit(false);
    		int plazasLibres = 0;
    		System.out.println("Consultando disponibilidad curso " + alumno.getIdCurso() + "...");
    		try (PreparedStatement psSelect = con.prepareStatement(sqlLeerBloquear)) {
    			psSelect.setInt(1, alumno.getIdCurso());
    			try (ResultSet rs = psSelect.executeQuery()) {
    				if (rs.next()) {
    					plazasLibres = rs.getInt("PLAZAS_LIBRES");
    				} else {
    					throw new SQLException("El curso " + alumno.getIdCurso() + " no existe.");
    				}
    			}
    		}
    		System.out.println("Plazas leídas: " + plazasLibres + ". Procesando matrícula...");
    		// Pausa de 4 segundos para provocar colisión
    		Thread.sleep(4000);
    		// 2. Comprobar regla de negocio con el dato protegido por el cerrojo
    		if (plazasLibres <= 0) {
    			throw new SQLException("No quedan plazas en el curso " + alumno.getIdCurso());
    		}
    		// 3. Insertar alumno (NUM explícito, no es AUTO_INCREMENT) y descontar plaza
    		try (PreparedStatement psInsert = con.prepareStatement(sqlInsertar);
    				PreparedStatement psUpdate = con.prepareStatement(sqlActualizarPlazas)) {
    			psInsert.setInt(1, alumno.getNum());
    			psInsert.setString(2, alumno.getNombre());
    			psInsert.setDate(3, alumno.getFnac());
    			if (alumno.getMedia() == null) {
    				psInsert.setNull(4, Types.DECIMAL);
    			} else {
    				psInsert.setDouble(4, alumno.getMedia());
    			}
    		psInsert.setInt(5, alumno.getIdCurso());
    		psInsert.executeUpdate();
    		psUpdate.setInt(1, alumno.getIdCurso());
    		psUpdate.executeUpdate();
    		}
    		new AuditoriaDAO().registrarOperacion("matriculacion de un alumno");
    		// 4. Confirmar transacción y liberar el bloqueo para el siguiente puesto
    		con.commit();
    		System.out.println("[ÉXITO] Alumno " + alumno.getNombre() + " matriculado.");
    		} catch (SQLException | InterruptedException e) {
    		System.err.println("[CANCELADO - ROLLBACK] Motivo: " + e.getMessage());
    		try {
    			if (con != null) con.rollback();
    		} catch (SQLException ex) {
    			System.err.println("Error al hacer rollback: " + ex.getMessage());
    		}
    		} finally {
    			try {
    				if (con != null) con.setAutoCommit(true);
    			} catch (SQLException ex) {
    				System.err.println("Error restaurando autoCommit: " + ex.getMessage());
    			}
    		}
    	}

}
