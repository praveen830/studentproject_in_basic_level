import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
@WebServlet("/createdatabase")

public class createdatabaseservelt extends HttpServlet{
	private static final String driver="com.mysql.cj.jdbc.Driver";
	private static final String url="jdbc:mysql://localhost:3306/";
	private static final String username="root";
	private static final String password="Root";
	private static Connection conn;
	private static PreparedStatement pmst;
@Override
protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	String database=req.getParameter("database");
	// TODO Auto-generated method stub
	try {
		
		
		Class.forName(driver);
		conn=DriverManager.getConnection(url, username, password);
		String sql="create database   "+database;
		pmst=conn.prepareStatement(sql);
		
		int i= pmst.executeUpdate();
		if(i>0) {
			resp.sendRedirect("tablecreation.jsp");
		}
		else {
			resp.sendRedirect("createdatabase.jsp");
		}
			
		conn.close();
		pmst.close();
		
	} catch (Exception e) {
		// TODO: handle exception
		e.printStackTrace();
	}

}



}

