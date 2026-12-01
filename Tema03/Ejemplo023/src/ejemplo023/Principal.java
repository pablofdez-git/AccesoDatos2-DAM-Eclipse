package ejemplo023;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.sql.Date;
import java.util.Scanner;

public class Principal {

	public static void main(String[] args) {
		
		String url = "jdbc:mysql://localhost:3306/instituto?useUnicode=true&characterEncoding=UTF-8";
        final String USER = "aidaRdgz";
        final String PWD = "1234";
        
        String sql = "INSERT INTO CURSOS (NOMBRE, TUTOR) VALUES (?, ?)";

        try (Connection con = DriverManager.getConnection(url, USER, PWD);
        	     PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

        	    ps.setString(1, "1º DAW");
        	    ps.setString(2, "Elena Navarro");
        	    ps.executeUpdate();

        	    try (ResultSet rsKeys = ps.getGeneratedKeys()) {
        	        if (rsKeys.next()) {
        	            int idCursoGenerado = rsKeys.getInt(1);
        	            System.out.println("Curso creado con ID: " + idCursoGenerado);
        	        }
        	    }
        	} catch (SQLException e) {
        	    System.err.println("Error al crear curso: " + e.getMessage());
        	}

	}
}
