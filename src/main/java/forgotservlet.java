import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
@WebServlet("/forgot")
public class forgotservlet extends HttpServlet {
	private static final String driver="com.mysql.cj.jdbc.Driver";
	private static final String url="jdbc:mysql://localhost:3306/student";
	private static final String user="root";
	private static final String pass="Root";
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String email=req.getParameter("email");
		String newpassword=req.getParameter("newpassword");
		String conformpassword=req.getParameter("conformpassword");
		if(!newpassword.equals(conformpassword)) {
			resp.sendRedirect("forgot.jsp");
			return;
		}
		// TODO Auto-generated method stub
		try {
			Class.forName(driver);
			Connection conn=DriverManager.getConnection(url, user, pass);
			String sql="update studentinformation set password=? where email=?";
			PreparedStatement pmst=conn.prepareStatement(sql);
			pmst.setString(1, newpassword);
			pmst.setString(2, email);
			
			int i=pmst.executeUpdate();
			if(i>0) {
				resp.sendRedirect("welcome.jsp");
			}else {
				resp.sendRedirect("forgot.jsp");
			}
			conn.close();
			pmst.close();
			
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
			}

}
