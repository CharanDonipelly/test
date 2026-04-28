package jdbc_steps;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class PreparedStatementUsingScannerClass {

	public static void main(String[] args) {
		System.out.println("enter Details");
		Scanner sc=new Scanner(System.in);
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/demo?user=root&&password=root");
			PreparedStatement ps=con.prepareStatement("insert into com values(?,?,?)");
			for (int i = 0; i < 2; i++) {
				System.out.println("enter cid");
				ps.setInt(1, sc.nextInt());
				System.out.println("enter name");
				ps.setString(2, sc.next());
				sc.nextLine();
				System.out.println("enter loc");
				ps.setString(3,sc.next());
				ps.executeUpdate();
				
				
				
				
			}
			System.out.println("entered successfully4");
		
		
		
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		

	}

}
