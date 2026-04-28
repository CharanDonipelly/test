package jdbc_steps;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class BatchProcess {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Statement st=null;
		Connection con=null;
		String q1="insert into employee values(101,'Rohit',38847.00,'captain','bombay',746732912)";
		String q2="delete from employee where eid=7";
		String q3="update employee set ename='sambar' where eid=7";
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			 con=DriverManager.getConnection("jdbc:mysql://localhost:3306/demo?user=root&&password=root");
			 st=con.createStatement();
//			st.addBatch("insert into employee values(7,'thala',70000.00,'tuktuk','chennai',648739776)");
//			st.addBatch("delete from employee where eid=2");
//			st.addBatch("update employee set ename='rowdy' where eid=3");
			 st.addBatch(q3);
			 st.addBatch(q1);
			 st.addBatch(q2);
			st.executeBatch();
			System.out.println("Batch Executed");
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		finally {
			if(st!=null)
			{
				try {
					st.close();
					System.out.println("statement closed");
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			if(con != null)
			{
				try {
					con.close();
					System.out.println("connection clposed");
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		}
	}

}









