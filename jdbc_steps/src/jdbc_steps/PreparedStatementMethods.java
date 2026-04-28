package jdbc_steps;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class PreparedStatementMethods {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con=	DriverManager.getConnection("jdbc:mysql://localhost:3306/demo?user=root&&password=root");
		PreparedStatement ps=con.prepareStatement("insert into demo.student values(?,?,?,?,?)");
		ps.setInt(1,201 );
		ps.setString(2, "prabhas");
		ps.setString(3,"Ap");
		ps.setDouble(4, 100.0);
		ps.setInt(5,465389303);
//		ps.executeUpdate();
		ps.setInt(1,07 );
		ps.setString(2, "thala");
		ps.setString(3,"Sambar");
		ps.setDouble(4, 10.0);
		ps.setInt(5,0000000000);
//		ps.executeUpdate();
		ps.setInt(1,45 );
		ps.setString(2, "Rohit");
		ps.setString(3,"Mumbai");
		ps.setDouble(4, 100.0);
		ps.setLong(5,8936436829l);
		ps.executeUpdate();
		System.out.println("inserted");
		
		
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
