import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
@WebServlet("/block")
public class blockservlet  extends HttpServlet{
	private static final String Driver ="com.mysql.cj.jdbc.Driver";
	private static final String url="jdbc:mysql://localhost:3306/student";
	private static final String user="root";
	private static final String pass="Root";
	private static Connection conn;
	private static PreparedStatement pmst;
	
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String name=req.getParameter("name");
		String password=req.getParameter("password");
		// TODO Auto-generated method stub
		try {
			Class.forName(Driver);
			conn=DriverManager.getConnection(url, user, pass);
			String sql="delete from studentinformation where name=? and password=?";
			pmst=conn.prepareStatement(sql);
			pmst.setString(1, name);
			pmst.setString(2, password);
			int row=pmst.executeUpdate();
			if(row>0) {
				resp.sendRedirect("NewFile.jsp");
			}
			else {
				resp.sendRedirect("block.jsp");
			}
			conn.close();
			pmst.close();
		} catch (Exception e) {
			e.printStackTrace();
			// TODO: handle exception
		}
		
	}

}
