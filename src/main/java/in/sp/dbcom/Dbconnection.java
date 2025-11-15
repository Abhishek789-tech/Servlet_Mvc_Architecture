package in.sp.dbcom;
import java.sql.Connection;
import java.sql.DriverManager;


public class Dbconnection {

	
	
	public static Connection getconnection() {
		Connection con = null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			 con = DriverManager.getConnection("jdbc:mysql://localhost:3306/MVC","root","Abhishek@123");
			 System.out.println("Database connected successfully!!");
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return con;
	}
}
