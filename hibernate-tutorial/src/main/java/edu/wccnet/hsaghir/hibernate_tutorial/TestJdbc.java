package edu.wccnet.hsaghir.hibernate_tutorial;

/**
 * Hello world!
 *
 */
import java.sql.Connection;
import java.sql.DriverManager;

/**
 * Hello world!
 *
 */
public class TestJdbc  
{
    public static void main( String[] args )
    {
    	
    	String jdbcUrl = "jdbc:mysql://localhost:3306/hb_student_tracker?useSSL=false";
    	String user = "hbstudent";
    	String pass = "hbstudent";
    	
        try {
        	
        	System.out.println("Connecting to database: " + jdbcUrl);
        	
        		Connection myConn = 
        				DriverManager.getConnection(jdbcUrl, user, pass);
        		
        		System.out.println("Connection Successful!!!");
        	
        }
        catch (Exception exc) {
			exc.printStackTrace();
		}
    }
}
