package moviebooking.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import moviebooking.util.DBUtil;

@WebServlet("/SignupServlet")
public class SignupServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        String username = request.getParameter("username");
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        String sql = "INSERT INTO users (username, email, password) VALUES (?, ?, ?)";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, email);
            ps.setString(3, password);

            int result = ps.executeUpdate();

            out.println("<html><body>");

            if (result > 0) {
                out.println("<h2>Registration Successful!</h2>");
                out.println("<p>Your account has been created.</p>");
                out.println("<a href='login.html'>Login Here</a>");
            }

            out.println("<hr>");
            out.println("Register Number: 721225ITDA39");
            out.println("<br>Server Time: " + new java.util.Date());

            out.println("</body></html>");

        } catch (Exception e) {

            out.println("<h2>Registration Failed!</h2>");
            out.println("<p>Email may already be registered.</p>");
            out.println("<a href='signup.html'>Try Again</a>");

            e.printStackTrace();
        }
    }
}