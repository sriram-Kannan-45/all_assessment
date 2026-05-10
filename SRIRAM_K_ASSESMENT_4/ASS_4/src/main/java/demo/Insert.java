package demo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class Insert {

	public static void main(String[] args)
	
	{
		// TODO Auto-generated method stub
		String url = "jdbc:mysql://localhost:3306/lib";
		String user = "root";
		String password = "1234";
		
		
		
		try
		{
			Connection conn = DriverManager.getConnection(url, user, password);
			System.out.println("Connection successful!");
			Statement smtm = conn.createStatement();
			
			ResultSet rs = smtm.executeQuery("SELECT * FROM books");
			
			while(rs.next())
            {
                System.out.println(rs.getInt("book_id") + " " + rs.getString("title") + " " + rs.getString("author"));
            }
			
			conn.close();
			
		}
		catch (Exception e) {
			System.out.println("Connection failed: " + e.getMessage());
		}

	}

}
