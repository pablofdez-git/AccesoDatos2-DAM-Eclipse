package instituto.daos;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import conexion.ConexionBD;

	public class AuditoriaDAO {
		// Lanza SQLException: si falla el log, la transacción principal también hace rollback
		public void registrarOperacion(String descripcionAccion) throws SQLException {	
			String sql = "INSERT INTO AUDITORIA_OPERACIONES "
					+ "(USUARIO_CONEXION, EQUIPO_CLIENTE, ACCION) "	+ "VALUES (CURRENT_USER(), ?, ?)";

			Connection con = ConexionBD.getInstanciaConexion().getConexion();
			String infoEquipo = "EQUIPO_DESCONOCIDO";
			try {
				InetAddress localHost = InetAddress.getLocalHost();
				infoEquipo = localHost.getHostName() + " [" + localHost.getHostAddress() + "]";
			} catch (UnknownHostException e) {
				// Si no puede resolver la interfaz de red, conserva el valor por defecto
			}
			try (PreparedStatement ps = con.prepareStatement(sql)) {
				ps.setString(1, infoEquipo);
				ps.setString(2, descripcionAccion);
				ps.executeUpdate();
			}
		}
	}