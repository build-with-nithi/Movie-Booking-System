package moviebooking;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/WelcomeServlet")
public class WelcomeServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        String username = null;
        int visits = 0;

        Cookie[] cookies = request.getCookies();

        if (cookies != null) {
            for (Cookie c : cookies) {

                if (c.getName().equals("username")) {
                    username = c.getValue();
                }

                if (c.getName().equals("visits")) {
                    try {
                        visits = Integer.parseInt(c.getValue());
                    } catch (NumberFormatException e) {
                        visits = 0;
                    }
                }
            }
        }

        out.println("<html><body>");

        if (username != null) {

            visits++;

            Cookie visitCookie = new Cookie(
                    "visits", String.valueOf(visits));

            visitCookie.setPath(request.getContextPath());
            response.addCookie(visitCookie);

            out.println("<h2>Welcome back, " + username + "!</h2>");

            out.println("<p>You have visited this page "
                    + visits + " times.</p>");

        } else {

            out.println("<h2>Hello, Guest!</h2>");

            out.println("<a href='name.html'>Enter Your Name</a>");
        }

        out.println("<hr>");

        out.println("<footer>");
        out.println("Register Number: 721225ITDA39");
        out.println("<br>Server Time: " + new java.util.Date());
        out.println("</footer>");

        out.println("</body></html>");
    }
}