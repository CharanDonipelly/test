package jdbc_steps;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class FetchingResults {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/demo?user=root&&password=root");
			Statement st=con.createStatement();
		ResultSet rs=	st.executeQuery("select * from student");
		System.out.println(rs.next());
		System.out.println(rs.getInt(1) + rs.getString(2) + rs.getString(3) + rs.getDouble(4) + rs.getLong(5));
		System.out.println(rs.next());
		System.out.println(rs.getInt(1) + rs.getString(2) + rs.getString(3) + rs.getDouble(4) + rs.getLong(5));
		System.out.println(rs.next());
		System.out.println(rs.getInt(1) + rs.getString(2) + rs.getString(3) + rs.getDouble(4) + rs.getLong(5));
		System.out.println(rs.next());
		System.out.println(rs.getInt(1) + rs.getString(2) + rs.getString(3) + rs.getDouble(4) + rs.getLong(5));
		System.out.println(rs.next());
		System.out.println(rs.getInt(1) + rs.getString(2) + rs.getString(3) + rs.getDouble(4) + rs.getLong(5));
		System.out.println(rs.next());
		System.out.println(rs.getInt(1) + rs.getString(2) + rs.getString(3) + rs.getDouble(4) + rs.getLong(5));
		System.out.println(rs.next());
		System.out.println(rs.getInt(1) + rs.getString(2) + rs.getString(3) + rs.getDouble(4) + rs.getLong(5));
//		System.out.println(rs.next());
//		System.out.println(rs.getInt(1) + rs.getString(2) + rs.getString(3) + rs.getDouble(4) + rs.getLong(5));
		System.out.println("results fetched");	
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
