package admin;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/AdminLogin")
public class AdminLogin extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private static final String URL =
            "jdbc:mysql://localhost:3306/Details?user=root&password=123456789";

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        int id;

        try {
            id = Integer.parseInt(request.getParameter("id"));
        } catch (NumberFormatException e) {
            response.sendRedirect("Admin.html");
            return;
        }

        String name = request.getParameter("name");
        String email = request.getParameter("email");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            try (
                Connection con = DriverManager.getConnection(URL);
                PreparedStatement pre = con.prepareStatement(
                        "SELECT * FROM Admin WHERE id=? AND name=? AND email=?")
            ) {

                pre.setInt(1, id);
                pre.setString(2, name);
                pre.setString(3, email);

                ResultSet rs = pre.executeQuery();

                if (rs.next()) {

                    HttpSession session = request.getSession();
                    session.setAttribute("id", id);
                    session.setAttribute("name", name);
                    session.setAttribute("email", email);

                    response.sendRedirect("Home.html");

                } else {

                    response.sendRedirect("Admin.html");

                }
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("<h2>" + e.getMessage() + "</h2>");
        }
    }
}