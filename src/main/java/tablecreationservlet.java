import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
@WebServlet("/tablecreation")
public class tablecreationservlet extends HttpServlet{
	private static final String driver="com.mysql.cj.jdbc.Driver";
	private static final String url="jdbc:mysql://localhost:3306/student";
	private static final String username="root";
	private static final String password="Root";
	private static Connection conn;
	private static PreparedStatement pmst;
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		// TODO Auto-generated method stub
		try {
			
			
			Class.forName(driver);
			conn=DriverManager.getConnection(url, username, password);
			 String sql = "CREATE TABLE studentinformation ("
                    + "id INT PRIMARY KEY AUTO_INCREMENT, "
                    + "name VARCHAR(50), "
                    + "section VARCHAR(50), "
                    + "class_name VARCHAR(50), "
                    + "email VARCHAR(100) UNIQUE, "
                    + "password VARCHAR(50), "
                    + "fathername VARCHAR(50), "
                    + "mothername VARCHAR(50), "
                    + "pinnumber VARCHAR(50)"
                    + ")";
			pmst=conn.prepareStatement(sql);
			
			int i= pmst.executeUpdate();
			if(i==0) {
				resp.sendRedirect("studentregister.jsp");
			}
			else {
				resp.sendRedirect("createdatabase.jsp");
			}
				
			conn.close();
			pmst.close();
	} catch (Exception e) {
		// TODO: handle exceptione.p
		e.printStackTrace();
	}
	}

}
