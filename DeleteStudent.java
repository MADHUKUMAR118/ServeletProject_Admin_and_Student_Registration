package student;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;


@WebServlet("/Delete")
public class DeleteStudent extends HttpServlet {
	private static final long serialVersionUID = 1L;
protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

	      int stdid=Integer.parseInt(request.getParameter("studentId"));
	        PrintWriter   writer=response.getWriter();
	       response.setContentType("text/html");

	        String url = "jdbc:mysql://localhost:3306/Details?user=root&password=123456789";

	        try {

	            Class.forName("com.mysql.cj.jdbc.Driver");
	            Connection con = DriverManager.getConnection(url);

	             PreparedStatement ps = con.prepareStatement("delete  from StudentDetails where stdid=?");
	             ps.setInt(1, stdid);
	            int row = ps.executeUpdate();
	            if(row > 0){

	                response.sendRedirect("DeleteStudent.html?msg=deleted");

	            }
	            else{

	                response.sendRedirect("DeleteStudent.html?msg=failed");

	            }
	
	        }
	        catch(Exception e) {
	        	writer.println("<h1 style=color:red>"+e+"</h1>");
	        }

	
	
	
	
	
	
		
	}

}
