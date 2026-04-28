package newpackage;

public class demo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Hello");
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			System.out.println("hii");
			e.printStackTrace();
		}

	}

}
