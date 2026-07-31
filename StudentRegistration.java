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


@WebServlet("/Registration")
public class StudentRegistration extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
   
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		        int stdid= Integer.parseInt(request.getParameter("studentId"));
		       String name=request.getParameter("studentName");
		       String email = request.getParameter("email");
		        String gender =request.getParameter("gender");
		        String fname=  request.getParameter("fatherName");
		         String mname = request.getParameter("motherName");
		         String password=request.getParameter("password");
		        String address=request.getParameter("address");
		        String URL="jdbc:mysql://localhost:3306/Details?user=root&password=123456789";
		        PrintWriter writer=response.getWriter();
		                           response.setContentType("text/html");
		                           
		                           try {
									Class.forName("com.mysql.cj.jdbc.Driver");
								Connection	con=DriverManager.getConnection(URL);
					PreparedStatement pre= con.prepareStatement("insert into StudentDetails(stdid,name,email,password,gender,fname,mname,address)values(?,?,?,?,?,?,?,?)");
					                    pre.setInt(1, stdid);
					                    pre.setString(2, name);
					                    pre.setString(3, email);
					                    pre.setString(4, password);
					                    pre.setString(5,gender);
					                    pre.setString(6,fname);
					                    pre.setString(7,mname);
					                    pre.setString(8, address);
					                   int row =pre.executeUpdate();
					                   if(row>0) {
					                	   writer.println("<html>");
					                	    writer.println("<head><title>registration</title></head>");
					                	    writer.println("<body style='text-align:center;font-family:Arial;margin-top:100px;'>");

					                	    writer.println("<h1 style='color:green;'>REGISTRATION SUCCESSFUL</h1>");
//					                	    writer.println("<h2 style='color:blue;'>Welcome to Servlet!</h2>");

					                	    writer.println("<a href='Home.html'>");
					                	    writer.println("<button style='padding:10px 25px;font-size:18px;'>GO HOME</button>");
					                	    writer.println("</a>");

					                	    writer.println("</body>");
					                	    writer.println("</html>");
					                   }
					                   else {
					                	   response.sendRedirect("StudentRegistration.html");
					                   }
										
								} catch (Exception e) {
									
									writer.println("<h1 stlye=color:red>"+e+"</h1>");
									e.printStackTrace();
								}
	}

}
