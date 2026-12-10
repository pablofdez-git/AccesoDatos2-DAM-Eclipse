package conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {
	
	private static ConexionBD instanciaConexion = null;		// Guarda la instancia única del singleton
															// Es estatica porque pertenece a la clase (debe ser compartida por 
															//					toda la clase, pero la misma para todos los objetos)
															// Si vale null, significa que aún no existe ninguna instancia creada.
	
	private Connection conexion = null;						// No es estática, pertence al único objeto singleton de la clase. 
															// Representa la conexión real con la BBDD				
	
    // Variables de acceso a la BD (datos necesarios para conectar con la BBDD)
	// Son contantes y privadas, ya que no se modifican durante la ejecución y solo la clase las usa
    private static final String url = "jdbc:mysql://127.0.0.1:3306/fruteria";
    private static final String user = "aida";
    private final static String pwd = "1234";

    
    // Constructor privado - evitar que se puedan crear objetos de la clase invocandolo directamente con new
    // Esencia del patrón singleton 
    private ConexionBD() {
        conectar();				
    }
    
    // Metodo privado que realiza la conexion real con la base de datos
    // Solo creara conexion si esta no existe o esta cerrada.
    // En caso de que exista no creara nada (esto no es un problema, ya que este metodo 
    // 			se llama desde getConexion() de esta misma clase y se controla esta posibilidad).
    private void conectar() {
    	try {
            if (conexion == null || conexion.isClosed()) {
                conexion = DriverManager.getConnection(url, user, pwd);
            }
        } catch (SQLException e) {
            System.out.println("Error al conectar a la base de datos: " + e.getMessage());
        }
    }

    
    // Cierra la conexión, si está abierta. -> Se suele invocar una única vez al finalizar el programa
    // Es público para que otras clases puedan cerrar la BD.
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

    
    // ESTE METODO ES LA CLAVE DEL PATRÓN SINGLETON
    // Si aún no existe la instancia (null) la crea (esto solo sucede la primera vez)
    // Si ya existe conexión la devuelve directamente
    // Es un metodo estático para poder llamarlo sin necesidad de tener un objeto de la clase
    // Este metodo constituye la unica forma de conseguir el objeto, ya que no se pueden crear otros
    public static ConexionBD getInstanciaConexion() {
        if (instanciaConexion == null) {
        	System.out.println("Soy una nueva conexion");		//Solo debe mostrarse en la primera ejecución
            instanciaConexion = new ConexionBD();				//Llama al constructor
        }
        return instanciaConexion;
    }
    
    
    // Devuelve el objeto Connection para que las clases DAO puedan usarlo.
    // Comprueba si la conexión se ha cerrado y la reabre automáticamente si hace falta.
    public Connection getConexion() {
    	try {
			if (conexion == null || conexion.isClosed()) {
			    conectar();  			// Reabrir la conexión si está cerrada
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        return conexion;
    }

}
