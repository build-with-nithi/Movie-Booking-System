package moviebooking.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import moviebooking.util.DBUtil;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        String sql = "SELECT * FROM users WHERE email = ? AND password = ?";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            out.println("<html><body>");

            if (rs.next()) {

                String username = rs.getString("username");

                out.println("<h2>Login Successful!</h2>");
                out.println("<h3>Welcome, " + username + "!</h3>");

            } else {

                out.println("<h2>Invalid Email or Password!</h2>");
                out.println("<a href='login.html'>Try Again</a>");
            }

            out.println("<hr>");
            out.println("Register Number: 721225ITDA39");
            out.println("<br>Server Time: " + new java.util.Date());

            out.println("</body></html>");

        } catch (Exception e) {

            out.println("<h2>Login Error!</h2>");
            out.println("<p>Unable to connect to the database.</p>");

            e.printStackTrace();
        }
    }
}