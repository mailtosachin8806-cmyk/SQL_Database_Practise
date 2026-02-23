package SQLConnection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class JDBCSQLConnection {
	
	public static void main(String[] args) throws SQLException {
		
		String host = "localhost";
		String port = "3306"; 
		Connection conn = DriverManager.getConnection("jdbc:mysql://" + host + ":" + port + "/logincredentials","root","Sachin@8806");
		
		Statement smt = conn.createStatement();
		ResultSet rs = smt.executeQuery("select * from usercredentials where scenario = 'zerobalancecard'");
		String username = null ;
		if (rs.next()) {
			username  = rs.getString("username");
            System.out.println(rs.getString("username"));
            System.out.println(rs.getString("password"));
        }
		System.out.println("username is : " + username);
        conn.close();
		
	}

}
