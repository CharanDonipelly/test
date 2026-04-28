package jdbc_steps;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class InsertMultipleRecords {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con=	DriverManager.getConnection("jdbc:mysql://localhost:3306/demo?user=root&&password=root");
		Statement st=con.createStatement();
		st.executeUpdate("insert into student values(21,'abc','zz',50.5,938739202)");
		st.executeUpdate("insert into student values(22,'xyz','gdg',60.5,93873)");
		st.executeUpdate("insert into student values(23,'hgd','ccc',70.5,739202)");
		System.out.println("inserted multiple records");
		
		
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
