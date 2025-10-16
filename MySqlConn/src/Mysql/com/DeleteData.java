package Mysql.com;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class DeleteData {

	public static void main(String[] args) throws Exception {
		
		String email1 = "sanny@gmil.com";

		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc_db", "root", "root");

		PreparedStatement ps = con.prepareStatement("delete from register where email=?");
		
		ps.setString(1, email1);

		int i = ps.executeUpdate();

		if (i > 0) {
			System.out.println("Data Deleted SuccessFully..");
		} else {
			System.out.println("Delete Failed");
		}
	}

}
