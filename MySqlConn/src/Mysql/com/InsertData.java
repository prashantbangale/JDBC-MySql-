package Mysql.com;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class InsertData {

	public static void main(String[] args) throws Exception {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Name : ");
		String name1 = sc.next();
		
		System.err.println("Enter Email : ");
		String email1 =sc.next();
		
		System.out.println("Enter Password : ");
		String password1 =sc.next();
		
		System.out.println("Enter Gender : ");
		String gender1 =sc.next();
		
		System.out.println("Enter City : ");
		String city1 =sc.next();
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc_db","root","root");
		//System.out.println("SuccessFully Connected...");
		
		// directly add the value
		//PreparedStatement ps = con.prepareStatement("insert into register values('sanny','sanny@gmil.com','sanny212','male','mumbai')");
		
		// you can take values from user
		PreparedStatement ps = con.prepareStatement("insert into register values('"+name1+"','"+email1+"','"+password1+"','"+gender1+"','"+city1+"')");
		
		// this is positional parameter
//		PreparedStatement ps = con.prepareStatement("insert into register values(?,?,?,?,?)"); 
//		ps.setString(1, name1);
//		ps.setString(2, email1);
//		ps.setString(3, password1);
//		ps.setString(4, gender1);
//		ps.setString(5, city1);
			
		int i = ps.executeUpdate();
		
		if(i>0) {
			System.out.println("Data SuccessFully Added..");
		} else {
			System.out.println("Failed");
		}	
	}

}

/*
 * //--------Steps to connect Java with Database using JDBC--------- 
 * 
 * 1. Load & Register Driver 
 * 2. Create connection 
 * 3. Create Statement 
 * 4. Execute SQLStatement 
 * 5. Process the result 
 * 6. Close the connection
 */

