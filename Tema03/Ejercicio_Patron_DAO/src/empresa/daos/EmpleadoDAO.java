package empresa.daos;

import java.sql.*;

import empresa.pojos.Empleado;

public class EmpleadoDAO {
	
	private Connection conexion;
	private final String USUARIO = "pablo";
	private final String PASSWORD = "1234";
	private final String HOSTNAME_PORT = "127.0.0.1:3306";
	private final String BD = "Empresa";
	
	public EmpleadoDAO() {
		conexion = conectar();
	}
	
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
		if(conexion != null) {
			try {
				conexion.close();
				conexion = null;
			} catch (SQLException ex) {
                System.out.println("Error al cerrar la conexión.");
            }
		}
	}
	
	/*
	 * METODOS CRUD
	 */
	public boolean create(Empleado empleado) {
		if(empleado != null) {
			 String sql = "INSERT INTO Empleados (NUMEMP, NOMBRE, EDAD, OFICINA, PUESTO) VALUES (?,?,?,?,?)";
			 
			 try (PreparedStatement sentencia = conexion.prepareStatement(sql)){
				 sentencia.setInt(1, empleado.getNumemp());
				 sentencia.setString(2, empleado.getNombre());
				 sentencia.setInt(3, empleado.getEdad());
				 sentencia.setInt(4, empleado.getOficina());
				 sentencia.setString(5, empleado.getPuesto());
				 sentencia.executeUpdate();
				 return true;
			 } catch (SQLException ex) {
	                System.out.println("Error al insertar un nuevo curso.");
	            }
		}
		return false;
	}
	
	

}
