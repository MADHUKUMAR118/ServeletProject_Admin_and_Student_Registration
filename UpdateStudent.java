package student;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

@WebServlet("/UpdateStudent")
public class UpdateStudent extends HttpServlet {
	private static final long serialVersionUID = 1L;
protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

	HttpSession session=request.getSession();
     int Stdid= (int)session.getAttribute("stdid"); 
     String name=request.getParameter("studentName");
	 String email=request.getParameter("email");
	 String password=request.getParameter("password");
	 String gender=request.getParameter("gender");
	 String fname=request.getParameter("fatherName");
	 String mname=request.getParameter("motherName");
	 String address=request.getParameter("address");
	        PrintWriter   writer=response.getWriter();
	       response.setContentType("text/html");

	        String url = "jdbc:mysql://localhost:3306/Details?user=root&password=123456789";

	        try {

	            Class.forName("com.mysql.cj.jdbc.Driver");
	            Connection con = DriverManager.getConnection(url);

	             PreparedStatement ps = con.prepareStatement(
	                    "UPDATE StudentDetails SET name=?, email=?, password=?, gender=?, fname=?, mname=?, address=? WHERE stdid=?");

	            ps.setString(1, name);
	            ps.setString(2, email);
	            ps.setString(3, password);
	            ps.setString(4, gender);
	            ps.setString(5, fname);
	            ps.setString(6, mname);
	            ps.setString(7, address);
	            ps.setInt(8, Stdid);

	            int row = ps.executeUpdate();
	            if(row>0) {

            	    writer.println("<html>");
            	    writer.println("<head><title>Update Student</title></head>");
            	    writer.println("<body style='text-align:center;font-family:Arial;margin-top:100px;'>");

            	    writer.println("<h1 style='color:green;'>Updation Successful!</h1>");
//            	    writer.println("<h2 style='color:blue;'>Welcome to Servlet!</h2>");

            	    writer.println("<a href='Home.html'>");
            	    writer.println("<button style='padding:10px 25px;font-size:18px;'>GO HOME</button>");
            	    writer.println("</a>");

            	    writer.println("</body>");
            	    writer.println("</html>");
	            }
	            else {
	            	response.sendRedirect("UpdateStudent.html");
	            }
	
	        }
	        catch(Exception e) {
	        	writer.println("<h1 style=color:red>"+e+"</h1>");
	        }

	
	
	
	
	
	
		
	}

}
