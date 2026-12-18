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
		
		String url = "jdbc:mysql://172.16.11.10:3306/FRUTERIA?useUnicode=true&characterEncoding=UTF-8&allowPublicKeyRetrieval=true";
        final String USER = "alumno_dam";
        final String PWD = "Dam2026*";
        
        String sql = "INSERT INTO FRUTA (ID, NOMBRE) VALUES (?, ?)";

        try (Connection con = DriverManager.getConnection(url, USER, PWD);
        	     PreparedStatement ps = con.prepareStatement(sql)) {

        	    ps.setInt(1, 85);
        	    ps.setString(2, "Sandia");
        	    ps.executeUpdate();

        	} catch (SQLException e) {
        	    System.err.println("Error al insertar fruta: " + e.getMessage());
        	}

	}
}
