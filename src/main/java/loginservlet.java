import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
@WebServlet("/login")
public class loginservlet extends HttpServlet {
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String email=req.getParameter("email");
		String password=req.getParameter("password");
		// TODO Auto-generated method stub
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/student", "root", "Root");
			String s="select * from studentinformation where email=? and password=?";
			PreparedStatement pmst=conn.prepareStatement(s);
			pmst.setString(1, email);
			pmst.setString(2, password);
			ResultSet rs=pmst.executeQuery();
			if(rs.next()) {
				resp.sendRedirect("welcome.jsp");
			}else {
				// ❌ Wrong login → send error to same page
                req.setAttribute("error","email or password or mismatch");
                req.getRequestDispatcher("login.jsp").forward(req, resp);
				 
			}
			conn.close();
			pmst.close();
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
			}

}
