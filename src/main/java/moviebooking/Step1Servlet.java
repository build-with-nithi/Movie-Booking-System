package moviebooking;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/Step1Servlet")
public class Step1Servlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        // Get customer details from HTML form
        String customerName = request.getParameter("customerName");
        String movieName = request.getParameter("movieName");

        // Create a session
        HttpSession session = request.getSession();

        // Store customer details in session
        session.setAttribute("customerName", customerName);
        session.setAttribute("movieName", movieName);

        // Forward request to rate.html
        request.getRequestDispatcher("rate.html")
               .forward(request, response);
    }
}