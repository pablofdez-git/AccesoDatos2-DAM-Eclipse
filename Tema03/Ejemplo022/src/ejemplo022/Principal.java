package ejemplo022;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Principal {
	
	public static void main(String[] args) {
		
		String url = "jdbc:mysql://localhost:3306/instituto?useUnicode=true&characterEncoding=UTF-8";
        final String USER = "aidaRdgz";
        final String PWD = "1234";
        
        String sqlIns = "INSERT INTO alumnos(num, nombre, fnac, media, id_curso) VALUES (?,?,?,?,?)";
        String sqlSel = "SELECT num, nombre, media FROM alumnos WHERE id_curso = ? AND media>=?";

        try (Connection con = DriverManager.getConnection(url, USER, PWD)) {

            // 1. Inserción parametrizada de un alumno sin nota inicial
            try (PreparedStatement psIns = con.prepareStatement(sqlIns)) {
                int i = 1;
                psIns.setInt(i++, 20);
                psIns.setString(i++, "Marta López");
                psIns.setDate(i++, java.sql.Date.valueOf("2005-04-12"));
                psIns.setNull(i++, java.sql.Types.DECIMAL); 		// Guarda NULL en el campo media
                psIns.setInt(i++, 1);
                psIns.executeUpdate();	 
            }

            // 2. Consulta parametrizada de aprobados en el curso 1
            try (PreparedStatement psSel = con.prepareStatement(sqlSel)) {
                psSel.setInt(1, 1);
                psSel.setDouble(2, 5.0);
                try (ResultSet rs = psSel.executeQuery()) { 
                    while (rs.next()) {
                        System.out.println(rs.getString("nombre") + " - Nota: " + rs.getDouble("media"));
                    }
                }
            }
        } catch (SQLException e) {
            System.err.println("Error SQL: " + e.getMessage());
        }
	}
}
