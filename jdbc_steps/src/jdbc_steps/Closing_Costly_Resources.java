package jdbc_steps;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Closing_Costly_Resources {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Statement st=null;
		Connection con=null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			 con=DriverManager.getConnection("jdbc:mysql://localhost:3306/demo?user=root&&password=root");
			 st=con.createStatement();
			st.executeUpdate("delete from student where sid=7");
			System.out.println("record deleted");
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		finally {
			
			
			try {
				st.close();
//				System.out.println("enter valid table name");
				
			}
			catch(SQLException e)
			{
				e.printStackTrace();
			}
			
			
		}

	}

}
