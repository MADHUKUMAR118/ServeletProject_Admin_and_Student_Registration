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

@WebServlet("/StudentByID")
public class StudentById extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter writer = response.getWriter();

        int stdid = Integer.parseInt(request.getParameter("studentId"));

        String url = "jdbc:mysql://localhost:3306/Details?user=root&password=123456789";

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(url);

            PreparedStatement ps = con.prepareStatement(
                    "SELECT * FROM StudentDetails WHERE stdid=?");

            ps.setInt(1, stdid);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                writer.println("<!DOCTYPE html>");
                writer.println("<html>");
                writer.println("<head>");
                writer.println("<title>Student Details</title>");

                writer.println("<style>");
                writer.println("*{margin:0;padding:0;box-sizing:border-box;font-family:'Segoe UI',sans-serif;}");
                writer.println("body{display:flex;justify-content:center;align-items:center;min-height:100vh;background:linear-gradient(135deg,#667eea,#764ba2,#6dd5ed);}");
                writer.println(".container{width:700px;background:rgba(255,255,255,.15);backdrop-filter:blur(20px);padding:35px;border-radius:20px;color:white;box-shadow:0 10px 30px rgba(0,0,0,.35);}");
                writer.println("h1{text-align:center;margin-bottom:30px;}");
                writer.println("table{width:100%;border-collapse:collapse;}");
                writer.println("th,td{padding:15px;border-bottom:1px solid rgba(255,255,255,.2);}");
                writer.println("th{width:35%;text-align:left;background:rgba(255,255,255,.15);}");
                writer.println("td{background:rgba(255,255,255,.08);}");
                writer.println(".buttons{text-align:center;margin-top:30px;}");
                writer.println("button{padding:12px 25px;margin:10px;border:none;border-radius:30px;font-size:16px;color:white;cursor:pointer;}");
                writer.println(".home{background:#28a745;}");
                writer.println(".back{background:#ff9800;}");
                writer.println("</style>");

                writer.println("</head>");
                writer.println("<body>");

                writer.println("<div class='container'>");

                writer.println("<h1>🎓 Student Details</h1>");

                writer.println("<table>");

                writer.println("<tr><th>Student ID</th><td>" + rs.getInt("stdid") + "</td></tr>");
                writer.println("<tr><th>Student Name</th><td>" + rs.getString("name") + "</td></tr>");
                writer.println("<tr><th>Email</th><td>" + rs.getString("email") + "</td></tr>");
                writer.println("<tr><th>Password</th><td>" + rs.getString("password") + "</td></tr>");
                writer.println("<tr><th>Gender</th><td>" + rs.getString("gender") + "</td></tr>");
                writer.println("<tr><th>Father Name</th><td>" + rs.getString("fname") + "</td></tr>");
                writer.println("<tr><th>Mother Name</th><td>" + rs.getString("mname") + "</td></tr>");
                writer.println("<tr><th>Address</th><td>" + rs.getString("address") + "</td></tr>");

                writer.println("</table>");

                writer.println("<div class='buttons'>");

                writer.println("<button class='home' onclick=\"location.href='Home.html'\">🏠 Home</button>");

                writer.println("<button class='back' onclick='history.back()'>⬅ Back</button>");

                writer.println("</div>");

                writer.println("</div>");

                writer.println("</body>");
                writer.println("</html>");

            } else {

                writer.println("<script>");
                writer.println("alert('Student ID Not Found');");
                writer.println("location='StudentById.html';");
                writer.println("</script>");

            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {

            writer.println("<h2 style='color:red;text-align:center;margin-top:100px;'>");
            writer.println(e.getMessage());
            writer.println("</h2>");

            e.printStackTrace();

        }

    }
}