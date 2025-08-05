package servlets;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.UUID;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.Booking;
import model.Search;
import util.DatabaseUtil;

@WebServlet("/booking")
public class BookingServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Get booking details from the request
        String passengerName = request.getParameter("pname");
        String passengerEmail = request.getParameter("email");
        String passengerPhone = request.getParameter("phone");
        String nameOnCard = request.getParameter("name_on_card");
        String cardDetails = request.getParameter("card_details");
        
        // Validate input
        if (passengerName == null || passengerName.trim().isEmpty() ||
            passengerEmail == null || passengerEmail.trim().isEmpty() ||
            passengerPhone == null || passengerPhone.trim().isEmpty() ||
            nameOnCard == null || nameOnCard.trim().isEmpty() ||
            cardDetails == null || cardDetails.trim().isEmpty()) {
            
            response.sendRedirect("payment.jsp?error=Please fill all fields");
            return;
        }
        
        // Store payment details in Booking model
        Booking.name_on_card = nameOnCard;
        Booking.card_details = cardDetails;
        
        // Save booking to database
        boolean bookingSaved = saveBooking(passengerName, passengerEmail, passengerPhone);
        
        if (bookingSaved) {
            // Redirect to thank you page
            response.sendRedirect("thank-you.jsp");
        } else {
            response.sendRedirect("payment.jsp?error=Booking failed. Please try again.");
        }
    }
    
    private boolean saveBooking(String passengerName, String passengerEmail, String passengerPhone) {
        Connection connection = null;
        PreparedStatement pstmt = null;
        
        try {
            connection = DatabaseUtil.getConnection();
            
            String sql = "INSERT INTO booking (booking_id, flight_id, passenger_name, passenger_email, passenger_phone, ticket_price) VALUES (?, ?, ?, ?, ?, ?)";
            pstmt = connection.prepareStatement(sql);
            
            // Generate unique booking ID
            String bookingId = UUID.randomUUID().toString();
            
            pstmt.setString(1, bookingId);
            pstmt.setString(2, Booking.flight_booking_id);
            pstmt.setString(3, passengerName);
            pstmt.setString(4, passengerEmail);
            pstmt.setString(5, passengerPhone);
            pstmt.setBigDecimal(6, new java.math.BigDecimal(Booking.ticket_price));
            
            int result = pstmt.executeUpdate();
            return result > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            DatabaseUtil.closeResources(connection, pstmt, null);
        }
    }
} 