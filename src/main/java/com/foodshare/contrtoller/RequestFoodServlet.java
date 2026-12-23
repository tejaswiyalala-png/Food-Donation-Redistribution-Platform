package com.foodshare.contrtoller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.foodshare.dao.DBConnection;

@WebServlet("/RequestFoodServlet")
public class RequestFoodServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String foodId = request.getParameter("foodId");

        try {
            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO food_requests (food_id, requester_id, status) VALUES (?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, Integer.parseInt(foodId));
            ps.setInt(2, 1);
            ps.setString(3, "Pending");

            ps.executeUpdate();

            response.setContentType("text/html;charset=UTF-8");

            response.getWriter().println(
                "<!DOCTYPE html>" +
                "<html><head>" +
                "<title>Request Successful</title>" +
                "<link rel='stylesheet' href='"
                + request.getContextPath() + "/style.css'>" +
                "</head><body>" +
                "<div class='success-message'>" +
                "<h2>✓ Success!</h2>" +
                "<p>Food requested successfully!</p>" +
                "<a href='index.html'>Back to Home</a>" +
                "</div></body></html>"
            );

            ps.close();
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
            response.getWriter().println("Database error: " + e.getMessage());
        }
    }
}