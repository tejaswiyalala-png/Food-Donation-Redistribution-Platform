package com.foodshare.contrtoller;


import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/HomeServlet")
public class HomeServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        HttpSession session = request.getSession(false);

        String role = null;

        if (session != null) {
            role = (String) session.getAttribute("role");
        }

        PrintWriter out = response.getWriter();

        out.println("<html><head><title>FoodShare - Home</title></head><body>");

        out.println("<h1>FoodShare</h1>");
        out.println("<h2>Welcome</h2>");

        if ("Donor".equalsIgnoreCase(role)) {

            out.println("<h3>Donor Options</h3>");

            out.println("<p><a href='donate.html'><button>Donate Food</button></a></p>");
            out.println("<p><a href='availableFood.html'><button>View Available Food</button></a></p>");
            out.println("<p><a href='ViewRequestsServlet'><button>View Food Requests</button></a></p>");

        } else if ("Recipient".equalsIgnoreCase(role)) {

            out.println("<h3>Recipient Options</h3>");

            out.println("<p><a href='availableFood.html'><button>View Available Food</button></a></p>");
            out.println("<p><a href='request.html'><button>Request Food</button></a></p>");

        } else if ("Volunteer".equalsIgnoreCase(role)) {

            out.println("<h3>Volunteer Options</h3>");

            out.println("<p><a href='availableFood.html'><button>View Available Food</button></a></p>");

        } else {

            out.println("<p>Role not found. Please login again.</p>");
        }

        out.println("</body></html>");
    }
}