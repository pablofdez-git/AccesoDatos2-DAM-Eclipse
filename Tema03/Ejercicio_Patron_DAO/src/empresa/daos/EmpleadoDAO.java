package empresa.daos;

import java.sql.*;
import java.util.*;

import conexion.ConexionBD;
import empresa.pojos.Empleado;

public class EmpleadoDAO {
		
	/*
	 * METODOS CRUD
	 */
	
	// Crear un nuevo empleado (NUMEMP no es autoincremental, lo da el usuario)
	public boolean create(Empleado empleado) {
		boolean creado = false;
		if (empleado != null) {
			String sql = "INSERT INTO EMPLEADOS (NUMEMP, NOMBRE, EDAD, OFICINA, PUESTO) VALUES (?, ?, ?, ?, ?)";
			Connection con = ConexionBD.getInstanciaConexion().getConexion();
			
			try (PreparedStatement sentencia = con.prepareStatement(sql)) {
				sentencia.setInt(1, empleado.getNumemp());
				sentencia.setString(2, empleado.getNombre());
				sentencia.setInt(3, empleado.getEdad());
				if (empleado.getOficina() == null) {
					sentencia.setNull(4, Types.INTEGER);
				} else {
					sentencia.setInt(4, empleado.getOficina());
				}
				sentencia.setString(5, empleado.getPuesto());
				
				creado = sentencia.executeUpdate() > 0;
			} catch (SQLException ex) {
				System.out.println("Error al insertar un nuevo empleado.");
			}
		}
		return creado;
	}
	
	// Leer un empleado por su NUMEMP
	public Empleado read(int numemp) {
		Empleado empleado = null;
		String sql = "SELECT * FROM EMPLEADOS WHERE NUMEMP = ?";
		Connection con = ConexionBD.getInstanciaConexion().getConexion();
		
		try (PreparedStatement sentencia = con.prepareStatement(sql)) {
			sentencia.setInt(1, numemp);
			
			try (ResultSet rs = sentencia.executeQuery()) {
				if (rs.next()) {
					int num = rs.getInt("NUMEMP");
					String nombre = rs.getString("NOMBRE");
					int edad = rs.getInt("EDAD");
					int oficinaVal = rs.getInt("OFICINA");
					Integer oficina = rs.wasNull() ? null : oficinaVal;
					String puesto = rs.getString("PUESTO");
					
					empleado = new Empleado(num, nombre, edad, oficina, puesto);
				}
			}
		} catch (SQLException ex) {
			System.out.println("Error al consultar un empleado.");
		}
		
		return empleado;
	}
	
	// Actualizar datos de un empleado
	public boolean update(Empleado empleado) {
		boolean actualizado = false;
		if (empleado != null) {
			String sql = "UPDATE EMPLEADOS SET NOMBRE = ?, EDAD = ?, OFICINA = ?, PUESTO = ? WHERE NUMEMP = ?";
			Connection con = ConexionBD.getInstanciaConexion().getConexion();
			try (PreparedStatement sentencia = con.prepareStatement(sql)) {
				sentencia.setString(1, empleado.getNombre());
				sentencia.setInt(2, empleado.getEdad());
				if (empleado.getOficina() == null) {
					sentencia.setNull(3, Types.INTEGER);
				} else {
					sentencia.setInt(3, empleado.getOficina());
				}
				sentencia.setString(4, empleado.getPuesto());
				sentencia.setInt(5, empleado.getNumemp());
				
				actualizado = sentencia.executeUpdate() > 0;
			} catch (SQLException ex) {
				System.out.println("Error al actualizar un empleado.");
			}
		}
		return actualizado;
	}
	
	// Eliminar un empleado por su NUMEMP
	public boolean delete(int numemp) {
		boolean eliminado = false;
		String sql = "DELETE FROM EMPLEADOS WHERE NUMEMP = ?";
		Connection con = ConexionBD.getInstanciaConexion().getConexion();
		
		try (PreparedStatement sentencia = con.prepareStatement(sql)) {
			sentencia.setInt(1, numemp);
			eliminado = sentencia.executeUpdate() > 0;
		} catch (SQLException ex) {
			System.out.println("Error al eliminar un empleado.");
		}
		return eliminado;
	}
	
	//Listado todos los empleados
	public static List<Empleado> listaEmpleados(){
		List<Empleado> listaEmpleados = new LinkedList<>();
		String sql = "SELECT * FROM EMPLEADOS";
		Connection con = ConexionBD.getInstanciaConexion().getConexion();
		
		try(Statement sentencia = con.createStatement()){
			ResultSet rs = sentencia.executeQuery(sql);
			 while(rs.next()) {
				 int numemp = rs.getInt("NUMEMP");
				 String nombre = rs.getString("NOMBRE");
				 int edad = rs.getInt("EDAD");
				 int oficinaVal = rs.getInt("OFICINA");
				 Integer oficina = rs.wasNull() ? null : oficinaVal;
				 String puesto = rs.getString("PUESTO");
				 
				 listaEmpleados.add(new Empleado(numemp, nombre, edad, oficina, puesto));
			}
		} catch (SQLException e) {
			System.out.println("Error al consultar la lista de empleados.");
		}
		
		return listaEmpleados;
		
	}
	
	// Listar empleados cuya edad está entre un mínimo y un máximo (ambos incluidos)
	public List<Empleado> listEmpleadosEntreEdades(int edadMin, int edadMax) {
		List<Empleado> lista = new LinkedList<>();
		String sql = "SELECT * FROM EMPLEADOS WHERE EDAD BETWEEN ? AND ? ORDER BY EDAD";
		Connection con = ConexionBD.getInstanciaConexion().getConexion();
		
		try (PreparedStatement sentencia = con.prepareStatement(sql)) {
			sentencia.setInt(1, edadMin);
			sentencia.setInt(2, edadMax);
			
			try (ResultSet rs = sentencia.executeQuery()) {
				while (rs.next()) {
					int num = rs.getInt("NUMEMP");
					String nombre = rs.getString("NOMBRE");
					int edad = rs.getInt("EDAD");
					int oficinaVal = rs.getInt("OFICINA");
					Integer oficina = rs.wasNull() ? null : oficinaVal;
					String puesto = rs.getString("PUESTO");
					
					lista.add(new Empleado(num, nombre, edad, oficina, puesto));
				}
			}
		} catch (SQLException ex) {
			System.out.println("Error al consultar los empleados por rango de edad.");
		}
		
		return lista;
	}
	
	// Contar los empleados que trabajan en una ciudad
	public int contarEmpleadosCiudad(String ciudad) {
		int total = 0;
		String sql = "SELECT COUNT(*) FROM EMPLEADOS E JOIN OFICINAS O ON E.OFICINA = O.OFICINA WHERE O.CIUDAD = ?";
		Connection con = ConexionBD.getInstanciaConexion().getConexion();
		
		try (PreparedStatement sentencia = con.prepareStatement(sql)) {
			sentencia.setString(1, ciudad);
			
			try (ResultSet rs = sentencia.executeQuery()) {
				if (rs.next()) {
					total = rs.getInt(1);
				}
			}
		} catch (SQLException ex) {
			System.out.println("Error al contar los empleados de la ciudad: " + ciudad);
		}
		
		return total;
	}
	
	
	public void insertarEmpleadosLote(List<Empleado> empleados) throws SQLException {
		String sql = "INSERT INTO EMPLEADOS (NUMEMP, NOMBRE, EDAD, OFICINA, PUESTO) VALUES (?, ?, ?, ?, ?)";
		Connection con = ConexionBD.getInstanciaConexion().getConexion();

		try {
			con.setAutoCommit(false);

			try (PreparedStatement ps = con.prepareStatement(sql)) {
				for (Empleado e : empleados) {
					ps.setInt(1, e.getNumemp());
					ps.setString(2, e.getNombre());

					if (e.getEdad() == null) {
						ps.setNull(3, Types.INTEGER);
					} else {
						ps.setInt(3, e.getEdad());
					}

					if (e.getOficina() == null) {
						ps.setNull(4, Types.INTEGER);
					} else {
						ps.setInt(4, e.getOficina());
					}

					ps.setString(5, e.getPuesto());
					ps.addBatch();
				}
				int[] resultados = ps.executeBatch();
				System.out.println("Empleados procesados en el lote: " + resultados.length);
			}
			
			con.commit();
			
		} catch (SQLException ex) {
			con.rollback();
			System.out.println("Transacción abortada (ROLLBACK): " + ex.getMessage());
			throw ex;
		} finally {
			con.setAutoCommit(true);
		}
	}
	
	
}
