package mgmt;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DBconnection {
	//global
	String DB_URL = "jdbc:mysql://localhost:3306/school";
	String USER = "root";
	String PASS = "";
	
	Statement stm;
	
	DBconnection(){
		try {
			Connection conn = DriverManager.getConnection(DB_URL,USER,PASS);
			stm = conn.createStatement();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	public static void main(String[] args) {
		new DBconnection();
	}
}