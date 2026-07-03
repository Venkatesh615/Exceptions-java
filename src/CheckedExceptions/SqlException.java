package CheckedExceptions;

import java.sql.DriverManager;
import java.sql.SQLException;

import com.sun.jdi.connect.spi.Connection;

public class SqlException {

	public static void main(String[] args) {
		try {
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/testdb","root","wrongpassword");
            System.out.println("Database Connected Successfully");
		}
		catch(SQLException e) {
			
		}
		finally {
			
		}

	}

}
