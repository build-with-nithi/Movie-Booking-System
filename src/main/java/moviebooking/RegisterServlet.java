
package moviebooking;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/RegisterServlet")

public class RegisterServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    // Returns Not specified if a field is empty
    private String getValue(HttpServletRequest request,
                            String fieldName) {

        String value = request.getParameter(fieldName);

        if (value == null || value.trim().isEmpty()) {
            return "Not specified";
        }

        return value.trim();
    }

    // Prevent HTML characters from being interpreted as markup
    private String escapeHTML(String value) {

        return value.replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;")
                    .replace("\"", "&quot;")
                    .replace("'", "&#39;");
    }

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        // Read all form fields
        String customerName = getValue(request, "customerName");

        String movieName = getValue(request, "movieName");

        String email = getValue(request, "email");

        String showTime = getValue(request, "showTime");

        String seatType = getValue(request, "seatType");

        String specialRequests =
                getValue(request, "specialRequests");

        // Read multiple checkbox values
        String[] snacksArray =
                request.getParameterValues("snacks");

        String snacks;

        if (snacksArray == null || snacksArray.length == 0) {
            snacks = "Not specified";
        } else {
            snacks = String.join(", ", snacksArray);
        }

        // Prepare HTML response
        response.setContentType("text/html;charset=UTF-8");

        PrintWriter out = response.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<title>Booking Details</title>");

        out.println("<style>");
        out.println("body { font-family: Arial; background:#eaf0f8; padding:30px; }");
        out.println(".container { background:white; width:600px; margin:auto; padding:25px; border-radius:10px; }");
        out.println("h2 { color:#174f7a; text-align:center; }");
        out.println("table { width:100%; border-collapse:collapse; }");
        out.println("td, th { border:1px solid #ccc; padding:12px; text-align:left; }");
        out.println("th { background:#dce8f4; }");
        out.println("footer { margin-top:20px; color:gray; font-size:13px; }");
        out.println("</style>");

        out.println("</head>");
        out.println("<body>");

        out.println("<div class='container'>");

        out.println("<h2>Movie Ticket Booking Details</h2>");

        out.println("<table>");

        out.println("<tr><th>Field</th><th>Value</th></tr>");

        out.println("<tr><td>Customer Name</td><td>"
                + escapeHTML(customerName) + "</td></tr>");

        out.println("<tr><td>Movie Name</td><td>"
                + escapeHTML(movieName) + "</td></tr>");

        out.println("<tr><td>Email</td><td>"
                + escapeHTML(email) + "</td></tr>");

        out.println("<tr><td>Show Time</td><td>"
                + escapeHTML(showTime) + "</td></tr>");

        out.println("<tr><td>Seat Type</td><td>"
                + escapeHTML(seatType) + "</td></tr>");

        out.println("<tr><td>Snacks</td><td>"
                + escapeHTML(snacks) + "</td></tr>");

        out.println("<tr><td>Special Requests</td><td>"
                + escapeHTML(specialRequests) + "</td></tr>");

        out.println("</table>");

        out.println("<p><b>Request Method:</b> "
                + request.getMethod() + "</p>");

        // Mandatory footer
        out.println("<footer>");

        out.println("Register Number: 721225ITDA39");

        out.println("<br>Server Time: " + new Date());

        out.println("</footer>");

        out.println("</div>");

        out.println("</body>");
        out.println("</html>");

        out.close();
    }
}
