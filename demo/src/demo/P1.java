package demo;

public class P1 {
	public static void main(String[]args)
	{
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("hello");
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			System.out.println("hii");
			e.printStackTrace();
		}
	}

}
