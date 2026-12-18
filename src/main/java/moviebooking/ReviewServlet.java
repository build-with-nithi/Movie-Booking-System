package moviebooking;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/ReviewServlet")
public class ReviewServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        HttpSession session = request.getSession(false);

        if (session == null ||
            session.getAttribute("customerName") == null ||
            session.getAttribute("movieName") == null) {

            out.println("<html><body>");
            out.println("<h2>Session expired - start again</h2>");
            out.println("<a href='step1.html'>Start Again</a>");

            out.println("<hr>");
            out.println("<footer>Register Number: 721225ITDA39"
                    + "<br>Server Time: " + new java.util.Date()
                    + "</footer>");

            out.println("</body></html>");
            return;
        }

        String experience = request.getParameter("experience");
        String screenQuality = request.getParameter("screenQuality");
        String bookingService = request.getParameter("bookingService");

        session.setAttribute("experience", experience);
        session.setAttribute("screenQuality", screenQuality);
        session.setAttribute("bookingService", bookingService);

        String customerName =
                (String) session.getAttribute("customerName");

        String movieName =
                (String) session.getAttribute("movieName");

        out.println("<html><body>");

        out.println("<h2>Movie Booking Feedback Details</h2>");

        out.println("<table border='1' cellpadding='10'>");

        out.println("<tr><th>Field</th><th>Value</th></tr>");

        out.println("<tr><td>Customer Name</td><td>"
                + customerName + "</td></tr>");

        out.println("<tr><td>Movie Name</td><td>"
                + movieName + "</td></tr>");

        out.println("<tr><td>Movie Experience</td><td>"
                + experience + "</td></tr>");

        out.println("<tr><td>Screen Quality</td><td>"
                + screenQuality + "</td></tr>");

        out.println("<tr><td>Booking Service</td><td>"
                + bookingService + "</td></tr>");

        out.println("<tr><td>Session ID</td><td>"
                + session.getId() + "</td></tr>");

        out.println("</table>");

        out.println("<br><a href='ReviewServlet'>Logout</a>");

        out.println("<hr>");

        out.println("<footer>Register Number: 721225ITDA39"
                + "<br>Server Time: " + new java.util.Date()
                + "</footer>");

        out.println("</body></html>");
    }

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        HttpSession session = request.getSession(false);

        if (session != null) {
            session.invalidate();
        }

        out.println("<html><body>");

        out.println("<h2>You have logged out!</h2>");

        out.println("<a href='step1.html'>Start Again</a>");

        out.println("<hr>");

        out.println("<footer>Register Number: 721225ITDA39"
                + "<br>Server Time: " + new java.util.Date()
                + "</footer>");

        out.println("</body></html>");
    }
}