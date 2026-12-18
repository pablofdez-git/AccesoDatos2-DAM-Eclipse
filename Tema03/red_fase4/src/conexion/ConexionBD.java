package conexion;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class ConexionBD {
	
	private static ConexionBD instanciaConexion = null;		
	private Connection conexion = null;	
	
     
    private ConexionBD() {
        conectar();				
    }
    
    
    private void conectar() {
    	Properties props = new Properties();
    	// Buscar db.properties en el directorio desde el que se ejecuta la aplicación
    	try (FileInputStream fis = new FileInputStream("db.properties")) {
			if (conexion == null || conexion.isClosed()) {
				props.load(fis);
				String url = props.getProperty("db.url");
				String user = props.getProperty("db.user");
				String pwd = props.getProperty("db.password");
				conexion = DriverManager.getConnection(url, user, pwd);
				System.out.println("[OK] Conectado al servidor: " + url);
			}
    	} catch (FileNotFoundException e) {
    		System.err.println("[ERROR] No se encuentra el fichero 'db.properties'.");
    	} catch (IOException e) {
    		System.err.println("[ERROR] Fallo al leer 'db.properties': " + e.getMessage());
    	} catch (SQLException e) {
    		System.err.println("[ERROR] Error al conectar a la BD: " + e.getMessage());
    	}
    }


    public void desconectar() {
        if (conexion != null) {
            try {
                conexion.close();
                conexion = null;
                System.out.println("Conexión cerrada.");
            } catch (SQLException e) {
                System.out.println("Error al cerrar la conexión: " + e.getMessage());
            }
        }
    }

    
    // 2. Punto de acceso global: crea la instancia solo la primera vez
    public static ConexionBD getInstanciaConexion() {
	    if (instanciaConexion == null) {
		    System.out.println("Soy una nueva conexion");
		    instanciaConexion = new ConexionBD();
	    }
	    return instanciaConexion;
    }
    // 3. Devuelve la conexión única compartida (reabriéndola si estuviera cerrada)
    public Connection getConexion() {
    	try {
		    if (conexion == null || conexion.isClosed()) {
		    	conectar();
		    }
		    } catch (SQLException e) {
		    	System.out.println("Error al comprobar estado de la conexión: " + e.getMessage());
		    }
	    return conexion;
    }

}