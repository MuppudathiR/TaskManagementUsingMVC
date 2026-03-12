package utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class DBConnection {


	private static DBConnection instance=null;
	
	final static String password="Sri@1234";
	private static Connection c;

	private DBConnection	() {
		
	}
	  
	  public final static String url="jdbc:mysql://localhost:3306/ToDos";
	  public final static String user="root";
	
	  public Connection getConnection() {
		    if (c == null) {
		    	try {
		    	    Class.forName("com.mysql.cj.jdbc.Driver");
		    	    c = DriverManager.getConnection(url, user, password);
		    	} catch (Exception e) {
		    	    e.printStackTrace();
		    	}

		    }
		    return c;
		}

	public static DBConnection getInstance() {
		if(instance == null) {
			instance= new DBConnection();
		}
		return instance;
	}
}
