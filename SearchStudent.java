package student;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/SearchStudent")
public class SearchStudent extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int stdid = Integer.parseInt(request.getParameter("studentId"));
        String password=request.getParameter("password");

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String url = "jdbc:mysql://localhost:3306/Details?user=root&password=123456789";

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(url);

            PreparedStatement ps = con.prepareStatement(
                    "SELECT * FROM StudentDetails WHERE stdid=? and password=?");

            ps.setInt(1, stdid);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();
           HttpSession session= request.getSession();
           session.setAttribute("stdid", stdid);
//           session.setAttribute("password", password);

            if (rs.next()) {
            	response.sendRedirect("UpdateStudent.html");
            	

            } else {
            	response.sendRedirect("Search.html");

                
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {

            out.println(e);

        }

    }

}