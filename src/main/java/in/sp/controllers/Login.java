package in.sp.controllers;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import in.sp.dbcom.Dbconnection;
import in.sp.modelclass.User;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/loginform")
public class Login extends HttpServlet{
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		PrintWriter out = resp.getWriter();
		resp.setContentType("text/html");
		String username = req.getParameter("email1");
		String pass = req.getParameter("password1");
		
		try {
			Connection con = Dbconnection.getconnection();
			String s = "SELECT * FROM register WHERE email = ? and password = ?";
			PreparedStatement ps = con.prepareStatement("s");
			ps.setString(1, username);
			ps.setString(2, pass);
			ResultSet rs = ps.executeQuery();
			if(rs.next()) {
				
				User user = new User();
				user.setName(rs.getString("name"));
				user.setName(rs.getString("email"));
				
				HttpSession session = req.getSession();
				session.setAttribute("session_user", user);
				resp.sendRedirect("/profile.jsp");
				
				
			}else {
				out.println("<h3 style='color:red'> Email id and password did not match </h3>");
				RequestDispatcher rd =  req.getRequestDispatcher("/login.html");
				
				rd.include(req, resp);
				
			}
			
			
		}catch(Exception e) {
			
		}
	}

}
