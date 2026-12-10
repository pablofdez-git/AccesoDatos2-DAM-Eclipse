package fruteria;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

import conexion.ConexionBD;

public class Principal {

	public static void main(String[] args) {
		
		ConexionBD conBD = ConexionBD.getInstanciaConexion();		// Se crea la instancia de la clase, que será única
																	// El objeto de tipo ConexionBD es un administrador, una capa de control que getiona la conexion real
																	// No crea una nueva conexión ni se conecta con la BBDD, solo obtiene la única instancia del administrador
																	// CONTROLA CUANDO SE CREA Y SE USA LA CONEXIÓN A LA BBDD
																	//		Oficina donde se controla si el cable esta enchufado, la impresora esta conectada/desconectada...
		
		try {
			Connection conexion = conBD.getConexion();				// Esto es la conexión real, la que se comunica con MySQL 
																	// Se obteien la conexión real, que permite operar con MySQL y los métodos de JDBC
																	// EJECUTA LAS TRANSACCIONES CON LA BBDD
																	//		Medio que realmente permite imprimir (pero sin "autorización" de la oficina no sirve para nada)
			Statement stmt = conexion.createStatement();
			String sql = "INSERT INTO fruta(id_fruta, nombre) VALUES (92, 'Pera')";
			stmt.executeUpdate(sql);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		

		ConexionBD con = ConexionBD.getInstanciaConexion();
		
		try {
			Connection conexion = con.getConexion();
			Statement stmt = conexion.createStatement();
			String sql = "INSERT INTO fruta(id_fruta, nombre) VALUES (98, 'Manzana')";
			stmt.executeUpdate(sql);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			conBD.desconectar();
			con.desconectar();
		}
		

		ConexionBD nuevaCon = ConexionBD.getInstanciaConexion();
		
		try {
			Connection c = nuevaCon.getConexion();
			Statement stmt = c.createStatement();
			String sql = "INSERT INTO fruta(id_fruta, nombre) VALUES (85, 'Arandano')";
			stmt.executeUpdate(sql);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		//Para comprobar que todas las conexiones son la misma (tienen la misma refrencia -> misma instancia de ConexionBD)
		System.out.println(conBD==con);
		System.out.println(conBD==nuevaCon);

	}

}
