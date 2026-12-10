package empresa.daos;

import java.sql.*;
import java.util.*;

import conexion.ConexionBD;
import empresa.pojos.Oficina;

public class OficinaDAO {
	
	/*
	 * METODOS CRUD
	 */
	
	// Crear una nueva oficina (OFICINA no es autoincremental, la da el usuario)
	public boolean create(Oficina oficina) {
		boolean creada = false;
		if (oficina != null) {
			String sql = "INSERT INTO OFICINAS (OFICINA, CIUDAD, SUPERFICIE, VENTAS) VALUES (?, ?, ?, ?)";
			Connection con = ConexionBD.getInstanciaConexion().getConexion();
			
			try (PreparedStatement sentencia = con.prepareStatement(sql)) {
				sentencia.setInt(1, oficina.getOficina());
				sentencia.setString(2, oficina.getCiudad());
				sentencia.setInt(3, oficina.getSuperficie());
				sentencia.setDouble(4, oficina.getVentas());
				
				creada = sentencia.executeUpdate() > 0;
			} catch (SQLException ex) {
				System.out.println("Error al insertar una nueva oficina.");
			}
		}
		return creada;
	}
	
	// Leer una oficina por su número de OFICINA
	public Oficina read(int idOficina) {
		Oficina oficina = null;
		String sql = "SELECT * FROM OFICINAS WHERE OFICINA = ?";
		Connection con = ConexionBD.getInstanciaConexion().getConexion();
		
		try (PreparedStatement sentencia = con.prepareStatement(sql)) {
			sentencia.setInt(1, idOficina);
			
			try (ResultSet rs = sentencia.executeQuery()) {
				if (rs.next()) {
					int id = rs.getInt("OFICINA");
					String ciudad = rs.getString("CIUDAD");
					int superficie = rs.getInt("SUPERFICIE");
					double ventas = rs.getDouble("VENTAS");
					
					oficina = new Oficina(id, ciudad, superficie, ventas);
				}
			}
		} catch (SQLException ex) {
			System.out.println("Error al consultar una oficina.");
		}
		
		return oficina;
	}
	
	// Actualizar datos de una oficina
	public boolean update(Oficina oficina) {
		boolean actualizada = false;
		if (oficina != null) {
			String sql = "UPDATE OFICINAS SET CIUDAD = ?, SUPERFICIE = ?, VENTAS = ? WHERE OFICINA = ?";
			Connection con = ConexionBD.getInstanciaConexion().getConexion();
			
			try (PreparedStatement sentencia = con.prepareStatement(sql)) {
				sentencia.setString(1, oficina.getCiudad());
				sentencia.setInt(2, oficina.getSuperficie());
				sentencia.setDouble(3, oficina.getVentas());
				sentencia.setInt(4, oficina.getOficina());
				
				actualizada = sentencia.executeUpdate() > 0;
			} catch (SQLException ex) {
				System.out.println("Error al actualizar una oficina.");
			}
		}
		return actualizada;
	}
	
	// Eliminar una oficina por su número de OFICINA
	public boolean delete(int idOficina) {
		boolean eliminada = false;
		String sql = "DELETE FROM OFICINAS WHERE OFICINA = ?";
		Connection con = ConexionBD.getInstanciaConexion().getConexion();
		
		try (PreparedStatement sentencia = con.prepareStatement(sql)) {
			sentencia.setInt(1, idOficina);
			eliminada = sentencia.executeUpdate() > 0;
		} catch (SQLException ex) {
			// Falla si hay empleados asignados a la oficina (FK fkOficina)
			System.out.println("Error al eliminar una oficina (¿tiene empleados asignados?).");
		}
		return eliminada;
	}
	
	public static List<Oficina> listaOficina(){
		List<Oficina> listaOficina = new LinkedList<>();
		String sql = "SELECT * FROM OFICINAS";
		Connection con = ConexionBD.getInstanciaConexion().getConexion();
		
		try(Statement sentencia = con.createStatement()){
			ResultSet rs = sentencia.executeQuery(sql);
			 while(rs.next()) {
				 int oficina = rs.getInt("OFICINA");
				 String ciudad = rs.getString("CIUDAD");
				 int superficie = rs.getInt("SUPERFICIE");
				 double ventas = rs.getDouble("VENTAS");
				 
				 listaOficina.add(new Oficina(oficina, ciudad, superficie, ventas));
			 }
			 
		} catch (SQLException e) {
			System.out.println("Error al consultar la lista de oficinas.");
		}
		return listaOficina;
	}
	
	public static List<Oficina> listaOficinasCiudad(String ciudad){
		List<Oficina> listaOficinasCiudad = new ArrayList<>();
		String sql = "SELECT * FROM OFICINAS WHERE CIUDAD = ?";
		Connection con = ConexionBD.getInstanciaConexion().getConexion();
		
		try(PreparedStatement sentencia = con.prepareStatement(sql)){
			sentencia.setString(1, ciudad);
			
			try(ResultSet rs = sentencia.executeQuery()){
				while(rs.next()) {
					int oficina = rs.getInt("OFICINA");
					String ciudadVal = rs.getString("CIUDAD");
					int superficie = rs.getInt("SUPERFICIE");
					double ventas = rs.getDouble("VENTAS"); 
					
					listaOficinasCiudad.add(new Oficina(oficina, ciudadVal,superficie, ventas));
				}
			}
			
		} catch (SQLException e) {
			System.out.println("Error al consultar las oficinas de la ciudad: "+ciudad);
		}
				
		return listaOficinasCiudad;
		
	}
	
	// Listar oficinas cuya superficie es mayor que la indicada
	public static List<Oficina> listaOficinasSuperficieMayor(int superficieMin){
		List<Oficina> lista = new ArrayList<>();
		String sql = "SELECT * FROM OFICINAS WHERE SUPERFICIE > ?";
		Connection con = ConexionBD.getInstanciaConexion().getConexion();
		
		try(PreparedStatement sentencia = con.prepareStatement(sql)){
			sentencia.setInt(1, superficieMin);
			
			try(ResultSet rs = sentencia.executeQuery()){
				while(rs.next()) {
					int oficina = rs.getInt("OFICINA");
					String ciudad = rs.getString("CIUDAD");
					int superficie = rs.getInt("SUPERFICIE");
					double ventas = rs.getDouble("VENTAS");
					
					lista.add(new Oficina(oficina, ciudad, superficie, ventas));
				}
			}
		} catch (SQLException e) {
			System.out.println("Error al consultar las oficinas por superficie.");
		}
		
		return lista;
	}
	
}
