package com.foodshare.contrtoller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.foodshare.dao.DBConnection;

@WebServlet("/AvailableFoodServlet")
public class AvailableFoodServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM food WHERE status = 'Pending'";

            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            response.getWriter().println("<!DOCTYPE html>");
            response.getWriter().println("<html>");
            response.getWriter().println("<head>");
            response.getWriter().println("<meta charset='UTF-8'>");
            response.getWriter().println("<meta name='viewport' content='width=device-width, initial-scale=1.0'>");
            response.getWriter().println("<title>FoodShare - Available Food</title>");

            response.getWriter().println(
                "<link rel='stylesheet' href='style.css'>"
            );

            response.getWriter().println("</head>");
            response.getWriter().println("<body>");

            // Navigation bar
            response.getWriter().println("<nav>");
            response.getWriter().println(
                "<div class='logo'>🍴 FoodShare</div>"
            );

            response.getWriter().println("<ul class='nav-links'>");
            response.getWriter().println(
                "<li><a href='index.html'>Home</a></li>"
            );
            response.getWriter().println(
                "<li><a href='AvailableFoodServlet'>Available Food</a></li>"
            );
            response.getWriter().println(
                "<li><a href='donate.html' class='btn'>Donate Food</a></li>"
            );
            response.getWriter().println("</ul>");
            response.getWriter().println("</nav>");

            // Main section
            response.getWriter().println("<div class='container'>");

            response.getWriter().println(
                "<div class='section-title'>" +
                "<h2>Available Food Donations</h2>" +
                "</div>"
            );

            response.getWriter().println("<div class='food-grid'>");

            while (rs.next()) {

                int id = rs.getInt("id");
                String foodName = rs.getString("food_name");
                int quantity = rs.getInt("quantity");
                String location = rs.getString("location");
                String foodType = rs.getString("food_type");
                String expiryDate = rs.getString("expiry_date");

                response.getWriter().println("<div class='food-card'>");

                response.getWriter().println(
                    "<div class='card-img' " +
                    "style=\"background-image: url('https://images.unsplash.com/photo-1504674900247-0877df9cc836?auto=format&fit=crop&w=600&q=80');\">"
                );

                response.getWriter().println(
                    "<span class='badge badge-pending'>Pending</span>"
                );

                response.getWriter().println("</div>");

                response.getWriter().println("<div class='card-body'>");

                response.getWriter().println(
                    "<h3 class='card-title'>" +
                    foodName +
                    "</h3>"
                );

                response.getWriter().println(
                    "<p class='card-info'>📍 " +
                    location +
                    "</p>"
                );

                response.getWriter().println(
                    "<p class='card-info'>🍽️ Quantity: " +
                    quantity +
                    "</p>"
                );

                response.getWriter().println(
                    "<p class='card-info'>🥗 Food Type: " +
                    foodType +
                    "</p>"
                );

                response.getWriter().println(
                    "<p class='card-info'>⏰ Expiry: " +
                    expiryDate +
                    "</p>"
                );

                response.getWriter().println("<div class='card-footer'>");

                response.getWriter().println(
                    "<a href='request.html?foodId=" +
                    id +
                    "' class='btn btn-sm'>Request Food</a>"
                );

                response.getWriter().println("</div>");

                response.getWriter().println("</div>");
                response.getWriter().println("</div>");
            }

            response.getWriter().println("</div>");
            response.getWriter().println("</div>");

            response.getWriter().println("</body>");
            response.getWriter().println("</html>");

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {

            e.printStackTrace();

            response.getWriter().println(
                "<h3>Database error: " +
                e.getMessage() +
                "</h3>"
            );
        }
    }
}