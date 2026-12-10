package conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {
	
	private static ConexionBD instanciaConexion = null;
	private Connection conexion = null;

	private static final String HOSTNAME_PORT = "127.0.0.1:3306";
	private static final String BD = "Empresa";
	
	private static final String url = "jdbc:mysql://"+ HOSTNAME_PORT + "/" + BD + "?useUnicode=true&characterEncoding=UTF-8"; 
	private static final String user = "pablo";
	private static final String pwd = "1234";
	
	private ConexionBD() {
		conectar();
	}
	
	private void conectar() {
		try {
			if(conexion == null || conexion.isClosed()) {
				conexion = DriverManager.getConnection(url, user, pwd);
			}
		} catch (SQLException e) {
            System.out.println("Error al conectar a la base de datos: " + e.getMessage());
        }
	}
	
	public void desconectar() {
		if(conexion != null) {
			try {
				conexion.close();
				conexion = null;
				System.out.println("Conexion cerrada");
			}catch (SQLException e) {
				System.out.println("Error al cerrar la conexión: " + e.getMessage());
			}
		}
	}
	
	public static ConexionBD getInstanciaConexion() {
		if (instanciaConexion == null) {
			System.out.println("Soy una nueva conexion");
			instanciaConexion = new ConexionBD();
		}
		return instanciaConexion;
	}
	
	public Connection getConexion() {
		try {
			if (conexion == null || conexion.isClosed()) {
				conectar();
			}
		}catch(SQLException e) {
			System.out.println("Error al comprobar el estado de la conexión: " + e.getMessage());
		}
		return conexion;
	}
	
	
	

}
