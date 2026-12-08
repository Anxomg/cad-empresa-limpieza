package Cad;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConectarBD {
	
		private static final String URL  = "jdbc:postgresql://localhost:5432/limpieza";
	    private static final String USER = "postgres";
	    private static final String PASS = "tu_password";

	    public static Connection getConexion() throws SQLException {
	        return DriverManager.getConnection(URL, USER, PASS);
	    }

}
