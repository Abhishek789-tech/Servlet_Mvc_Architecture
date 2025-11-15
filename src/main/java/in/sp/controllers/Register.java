package in.sp.controllers;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;

import in.sp.dbcom.Dbconnection;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/regform") 
public class Register extends HttpServlet {

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		PrintWriter out = resp.getWriter();
		resp.setContentType("text/html");
		//super.doPost(req, resp);
		
		String myname = req.getParameter("name1");
		String myemail = req.getParameter("email1");
		String mypass    =  req.getParameter("password1");
		
		try {
			Connection con = Dbconnection.getconnection();
			String inst = "INSERT INTO register Values(?,?,?)";
			PreparedStatement ps = con.prepareStatement(inst);
			ps.setString(1, myname);
			ps.setString(2, myemail);
			ps.setString(3, mypass);
			int count = ps.executeUpdate();
			if(count > 0) {
				out.println("<h3 style = 'color:green'>Register successfully</h3>");
				RequestDispatcher rd = req.getRequestDispatcher("/login.html");
				rd.include(req, resp);
			}else {
				out.println("<h3 style = 'color:red'> Not Register due to some error</h3>");
				RequestDispatcher rd = req.getRequestDispatcher("/register.html");
			}
			
		}catch(Exception e){
			e.printStackTrace();
		}
		
	}
}
