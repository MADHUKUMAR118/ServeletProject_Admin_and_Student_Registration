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
import java.sql.ResultSet;

@WebServlet("/StudentLogin")
public class StudentLogin extends HttpServlet {
	private static final long serialVersionUID = 1L;
  
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		                            int stdid  = Integer.parseInt(request.getParameter("studentId"));
		                              String email= request.getParameter("email");
		                              String password= request.getParameter("password");
		                          PrintWriter writer = response.getWriter();
		                          response.setContentType("text/html");
		                          final String URL="jdbc:mysql://localhost:3306/Details?user=root&password=123456789";
		                          
		                          try {
									Class.forName("com.mysql.cj.jdbc.Driver");
								Connection	con=DriverManager.getConnection(URL);
			PreparedStatement pre=con.prepareStatement("select * from StudentDetails where stdid=? and email=? and password=?");
			                    pre.setInt(1, stdid);
			                    pre.setString(2, email);
			                    pre.setString(3, password);
			                   ResultSet rs= pre.executeQuery();
			                   if(rs.next()) {

			                	    writer.println("<html>");
			                	    writer.println("<head><title>Student Login</title></head>");
			                	    writer.println("<body style='text-align:center;font-family:Arial;margin-top:100px;'>");

			                	    writer.println("<h1 style='color:green;'>LOGIN SUCCESSFUL</h1>");
			                	    writer.println("<h2 style='color:blue;'>Welcome to Servlet!</h2>");

//			                	    writer.println("<a href='Home.html'>");
//			                	    writer.println("<button style='padding:10px 25px;font-size:18px;'>GO HOME</button>");
//			                	    writer.println("</a>");

			                	    writer.println("</body>");
			                	    writer.println("</html>");

			                	}
			                	else{
			                	    response.sendRedirect("StudentLogin.html");
			                	}	
								} catch (Exception e) {
									writer.println("<h1 style=color:red>"+e+"</h1>");
									
									e.printStackTrace();
								}
		                          
		                          
	}

}
