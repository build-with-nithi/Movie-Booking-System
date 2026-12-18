package moviebooking;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/SaveServlet")
public class SaveServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        // Get username from HTML form
        String username = request.getParameter("username");

        // Create username cookie
        Cookie c = new Cookie("username", username);

        // Add cookie to response
        response.addCookie(c);

        // Display message
        out.println("<html><body>");

        out.println("<h2>Username Saved Successfully!</h2>");

        out.println("<p>Welcome, " + username + "</p>");

        out.println("<a href='WelcomeServlet'>Go to Welcome Page</a>");

        out.println("<hr>");

        out.println("<footer>");
        out.println("Register Number: 721225ITDA39");
        out.println("<br>Server Time: " + new java.util.Date());
        out.println("</footer>");

        out.println("</body></html>");
    }
}