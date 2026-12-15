package instituto.daos;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.LinkedList;
import java.util.List;

import conexion.ConexionBD;
import instituto.pojos.Alumno;
import instituto.pojos.Curso;

public class CursoDAO {

    /*
     * METODOS CRUD
     */

    // Crear un nuevo curso y recuperar su ID_CURSO autogenerado
    public int create(Curso curso) {
        int idGenerado = -1;
        if (curso != null) {
            String sql = "INSERT INTO CURSOS (NOMBRE, TUTOR) VALUES (?, ?)";
            Connection con = ConexionBD.getInstanciaConexion().getConexion();

            try (PreparedStatement sentencia = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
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
        Connection con = ConexionBD.getInstanciaConexion().getConexion();

        try (PreparedStatement sentencia = con.prepareStatement(sql)) {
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
            Connection con = ConexionBD.getInstanciaConexion().getConexion();

            try (PreparedStatement sentencia = con.prepareStatement(sql)) {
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
        Connection con = ConexionBD.getInstanciaConexion().getConexion();

        try (PreparedStatement sentencia = con.prepareStatement(sql)) {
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
        Connection con = ConexionBD.getInstanciaConexion().getConexion();

        try (Statement sentencia = con.createStatement();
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
    
    public void crearCursoConAlumnos(Curso nuevoCurso, List<Alumno> alumnosGrupo) {
		String sqlCurso = "INSERT INTO cursos (nombre, tutor) VALUES (?, ?)";
		String sqlAlumno = "INSERT INTO alumnos (num, nombre, fnac, media, id_curso) VALUES (?, ?, ?, ?, ?)";
		Connection con = ConexionBD.getInstanciaConexion().getConexion();
		
		try {
			con.setAutoCommit(false); 		// 1. Iniciar la transacción
			
			// Paso A: Insertar el curso y recuperar su id_curso autogenerado
			int idCursoGenerado = 0;
			
			try (PreparedStatement psCurso = con.prepareStatement(sqlCurso, Statement.RETURN_GENERATED_KEYS)) {
				
			psCurso.setString(1, nuevoCurso.getNombre());
			psCurso.setString(2, nuevoCurso.getTutor());
			psCurso.executeUpdate();
			
			try (ResultSet rs = psCurso.getGeneratedKeys()) {
				if (rs.next()) {
					idCursoGenerado = rs.getInt(1);
					nuevoCurso.setIdCurso(idCursoGenerado);
				}
			}
		}
			
			// Paso B: Insertar todos los alumnos vinculados a ese nuevo curso
			try (PreparedStatement psAl = con.prepareStatement(sqlAlumno)) {
				for (Alumno al : alumnosGrupo) {
					psAl.setInt(1, al.getNum());
					psAl.setString(2, al.getNombre());
					psAl.setDate(3, al.getFnac());
					if (al.getMedia() == null) {
					    psAl.setNull(4, java.sql.Types.DECIMAL);
					} else {
					    psAl.setDouble(4, al.getMedia());
					}
					psAl.setInt(5, idCursoGenerado);
					psAl.executeUpdate();
				}
			}
			
			con.commit(); 		// 2. Todo ok: confirmar curso y alumnos
			System.out.println("Curso " + idCursoGenerado + " y sus " + alumnosGrupo.size() + " alumnos guardados.");
		
		} catch (SQLException e) {
			System.err.println("Transacción abortada (ROLLBACK): " + e.getMessage());
			try {
				con.rollback();		// 3. Algo falló: deshacer todo (tampoco se guarda el curso)
			} catch (SQLException e1) {
				System.err.println("Error al ejecutar el rollback: " + e1.getMessage());
			} 		
			
		} finally {
			try {
	            if (con != null) {
	                con.setAutoCommit(true); // 4. Restaurar el comportamiento por defecto
	            }
	        } catch (SQLException ex) {
	            System.err.println("Error al restaurar autoCommit: " + ex.getMessage());
	        }
		}
    }

}
