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

@WebServlet("/UpdateRequestServlet")
public class UpdateRequestServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String requestId = request.getParameter("requestId");
        String status = request.getParameter("status");

        try {
            Connection con = DBConnection.getConnection();

            // 1. Get the food ID for this request
            String getFoodId = "SELECT food_id FROM food_requests WHERE id = ?";
            PreparedStatement ps1 = con.prepareStatement(getFoodId);

            ps1.setInt(1, Integer.parseInt(requestId));

            ResultSet rs = ps1.executeQuery();

            int foodId = 0;

            if (rs.next()) {
                foodId = rs.getInt("food_id");
            }

            rs.close();
            ps1.close();

            // 2. Update request status
            String updateRequest =
                    "UPDATE food_requests SET status = ? WHERE id = ?";

            PreparedStatement ps2 = con.prepareStatement(updateRequest);

            ps2.setString(1, status);
            ps2.setInt(2, Integer.parseInt(requestId));

            ps2.executeUpdate();
            ps2.close();

            // 3. If approved, mark food as Claimed
            if ("Approved".equals(status)) {

                String updateFood =
                        "UPDATE food SET status = 'Claimed' WHERE id = ?";

                PreparedStatement ps3 = con.prepareStatement(updateFood);

                ps3.setInt(1, foodId);

                ps3.executeUpdate();
                ps3.close();
            }

            con.close();

            // 4. Go back to requests page
            response.sendRedirect("ViewRequestsServlet");

        } catch (Exception e) {

            e.printStackTrace();

            response.getWriter().println(
                "Database error: " + e.getMessage()
            );
        }
    }
}