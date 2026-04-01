import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
@WebServlet("/studentregister")
public class studentregisterservlet extends HttpServlet {
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String name=req.getParameter("name");
		String section=req.getParameter("section");
		String class_name=req.getParameter("class_name");
		String email=req.getParameter("email");
		String password=req.getParameter("password");
		String fathername=req.getParameter("fathername");
		String mothername=req.getParameter("mothername");
		String pinnumber=req.getParameter("pinnumber");
		// TODO Auto-generated method stub
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/student", "root", "Root");
			String sql="insert into studentinformation (name,section,class_name,email,password,fathername,mothername,pinnumber)values(?,?,?,?,?,?,?,?)";
			PreparedStatement pmst=conn.prepareStatement(sql);
			pmst.setString(1, name);
			pmst.setString(2, section);
			pmst.setString(3, class_name);
			pmst.setString(4, email);
			pmst.setString(5, password);
			pmst.setString(6, fathername);
			pmst.setString(7, mothername);
			pmst.setString(8, pinnumber);
			int i=pmst.executeUpdate();
			if(i>0) {
				resp.sendRedirect("login.jsp");
				
			}else {
				resp.sendRedirect("studentregister.jsp");
			}
			
			conn.close();
			pmst.close();
		} catch (Exception e) {
			// TODO: handle exceptione
			e.printStackTrace();
		}
	}

}
