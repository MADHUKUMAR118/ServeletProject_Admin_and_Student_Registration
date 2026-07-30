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

@WebServlet("/AllStudents")
public class AllStudents extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        String url = "jdbc:mysql://localhost:3306/Details?user=root&password=123456789";

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(url);

            PreparedStatement ps =
                    con.prepareStatement("SELECT * FROM StudentDetails");

            ResultSet rs = ps.executeQuery();

            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>All Students</title>");

            out.println("<style>");

            out.println("*{margin:0;padding:0;box-sizing:border-box;font-family:'Segoe UI',sans-serif;}");

            out.println("body{background:linear-gradient(135deg,#667eea,#764ba2,#6dd5ed);padding:40px;}");

            out.println("h1{text-align:center;color:white;margin-bottom:30px;}");

            out.println(".container{width:95%;margin:auto;background:rgba(255,255,255,.15);backdrop-filter:blur(18px);padding:25px;border-radius:20px;box-shadow:0 10px 30px rgba(0,0,0,.3);}");

            out.println("table{width:100%;border-collapse:collapse;color:white;}");

            out.println("th{background:rgba(255,255,255,.25);padding:15px;font-size:18px;}");

            out.println("td{background:rgba(255,255,255,.10);padding:15px;text-align:center;}");

            out.println("tr:nth-child(even) td{background:rgba(255,255,255,.06);}");

            out.println("tr:hover td{background:rgba(255,255,255,.20);transition:.3s;}");

            out.println("button{margin-top:25px;padding:12px 25px;border:none;border-radius:30px;background:#28a745;color:white;font-size:16px;cursor:pointer;}");

            out.println("</style>");

            out.println("</head>");
            out.println("<body>");

            out.println("<div class='container'>");

            out.println("<h1>📚 All Student Details</h1>");

            out.println("<table>");

            out.println("<tr>");
            out.println("<th>ID</th>");
            out.println("<th>Name</th>");
            out.println("<th>Email</th>");
            out.println("<th>Password</th>");
            out.println("<th>Gender</th>");
            out.println("<th>Father Name</th>");
            out.println("<th>Mother Name</th>");
            out.println("<th>Address</th>");
            out.println("</tr>");

            while(rs.next()){

                out.println("<tr>");

                out.println("<td>"+rs.getInt("stdid")+"</td>");
                out.println("<td>"+rs.getString("name")+"</td>");
                out.println("<td>"+rs.getString("email")+"</td>");
                out.println("<td>"+rs.getString("password")+"</td>");
                out.println("<td>"+rs.getString("gender")+"</td>");
                out.println("<td>"+rs.getString("fname")+"</td>");
                out.println("<td>"+rs.getString("mname")+"</td>");
                out.println("<td>"+rs.getString("address")+"</td>");

                out.println("</tr>");

            }

            out.println("</table>");

            out.println("<center>");
            out.println("<button onclick=\"location.href='Home.html'\">🏠 Home</button>");
            out.println("</center>");

            out.println("</div>");

            out.println("</body>");
            out.println("</html>");

            rs.close();
            ps.close();
            con.close();

        }
        catch(Exception e){

            out.println("<h2 style='color:red;text-align:center;'>"+e.getMessage()+"</h2>");
            e.printStackTrace();

        }

    }
}