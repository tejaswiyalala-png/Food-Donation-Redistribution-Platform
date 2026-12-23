package com.foodshare.contrtoller;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.foodshare.dao.DBConnection;

@WebServlet("/ViewRequestsServlet")
public class ViewRequestsServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        out.println("<html><body>");
        out.println("<h2>Food Requests</h2>");

        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT id, food_id, requester_id, status FROM food_requests";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            out.println("<table border='1'>");
            out.println("<tr>");
            out.println("<th>Request ID</th>");
            out.println("<th>Food ID</th>");
            out.println("<th>Requester ID</th>");
            out.println("<th>Status</th>");
            out.println("<th>Action</th>");
            out.println("</tr>");

            while (rs.next()) {
                out.println("<tr>");
                out.println("<td>" + rs.getInt("id") + "</td>");
                out.println("<td>" + rs.getInt("food_id") + "</td>");
                out.println("<td>" + rs.getInt("requester_id") + "</td>");
                out.println("<td>" + rs.getString("status") + "</td>");
                out.println("<td>");

                out.println("<form action='UpdateRequestServlet' method='post'>");

                out.println("<input type='hidden' name='requestId' value='" 
                        + rs.getInt("id") + "'>");

                out.println("<button type='submit' name='status' value='Approved'>Approve</button>");

                out.println("<button type='submit' name='status' value='Rejected'>Reject</button>");

                out.println("</form>");

                out.println("</td>");
                out.println("</tr>");
            }

            out.println("</table>");

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
            out.println("<p>Database error: " + e.getMessage() + "</p>");
        }

        out.println("</body></html>");
    }
}