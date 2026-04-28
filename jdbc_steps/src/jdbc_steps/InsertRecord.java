package jdbc_steps;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class InsertRecord {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/demo?user=root&&password=root");
			Statement stm=con.createStatement();
			
			stm.executeUpdate("insert into student values(102,'teja','viz',65.5,8477930000)");
			stm.executeUpdate("insert into student values(103,'kiran','war',75.5,8007930000)");
			stm.executeUpdate("insert into student values(104,'shiva','viz',85.5,9477930000)");
			stm.executeUpdate("insert into student values(1056,'aravind','kar',95.5,6677930000)");
			System.out.println("record inserted successfully");
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
