package jdbc_steps;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class TableCreation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Driver Class Loaded and registered");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306","root","root");
			System.out.println("Connection Established");
			Statement st=con.createStatement();
			System.out.println("Platform Created");
			st.execute("create table demo.comp(cid int,cname varchar(40),loc varchar(40))");
			System.out.println("Table Craeted");
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
