package admin;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/AdminRegister")
public class AdminRegister extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private static final String URL =
            "jdbc:mysql://localhost:3306/Details?user=root&password=123456789";

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {
    	response.setContentType("text/html");
    PrintWriter writer =response.getWriter();
    	 int  id = Integer.parseInt(request.getParameter("id"));
    	 String name = request.getParameter("name");
         String email = request.getParameter("email");
         String phone=request.getParameter("phone");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            try (
                Connection con = DriverManager.getConnection(URL);
                PreparedStatement pre = con.prepareStatement(
                       "insert into Admin(id,name,email,phone)values(?,?,?,?)")
            ) {

                pre.setInt(1, id);
                pre.setString(2, name);
                pre.setString(3, email);
                pre.setString(4, phone);

                int row = pre.executeUpdate();

                if (row>0) {

                    response.sendRedirect("Home.html");

                } else {

                    response.sendRedirect("AdminRegistration.html");

                }
            }

        } catch (Exception e) {
            
            writer.println("<h2 style =color:red >" + e.getMessage() + "</h2>");
            e.printStackTrace();
        }
    }
}