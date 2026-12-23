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

/**
 * Servlet implementation class DonateFoodServlet
 */
@WebServlet("/DonateFoodServlet")
public class DonateFoodServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public DonateFoodServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		   response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		

		    String foodName = request.getParameter("foodName");
		    String quantity = request.getParameter("quantity");
		    String location = request.getParameter("location");
		    String foodType = request.getParameter("foodType");
		    String expiryDate = request.getParameter("expiryTime");

		    try {
		        Connection con = DBConnection.getConnection();

		        String sql = "INSERT INTO food (food_name, quantity, location, donor_id, status, food_type, expiry_date) VALUES (?, ?, ?, ?, ?, ?, ?)";

		        PreparedStatement ps = con.prepareStatement(sql);

		        ps.setString(1, foodName);
		        ps.setInt(2, Integer.parseInt(quantity));
		        ps.setString(3, location);
		        ps.setInt(4, 1);
		        ps.setString(5, "Pending");
		        ps.setString(6, foodType);
		        ps.setTimestamp(7, java.sql.Timestamp.valueOf(expiryDate.replace("T", " ") + ":00"));
		        

		        ps.executeUpdate();


response.setContentType("text/html;charset=UTF-8");

response.getWriter().println(
    "<!DOCTYPE html>" +
    "<html><head>" +
    "<title>Donation Successful</title>" +
    "<link rel='stylesheet' href='" + request.getContextPath() + "/style.css'>" +
    "</head><body>" +
    "<div class='success-message'>" +
    "<h2>&#10003; Success!</h2>" +
    "<p>Food donated successfully!</p>" +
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

	
