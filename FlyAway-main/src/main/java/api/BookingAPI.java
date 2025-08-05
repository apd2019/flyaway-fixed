package api;

import com.fasterxml.jackson.databind.ObjectMapper;
import util.DatabaseUtil;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@WebServlet("/api/flights/*/booked-seats")
public class BookingAPI extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private ObjectMapper objectMapper = new ObjectMapper();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws IOException {
        
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        
        try {
            // Extract flight ID from URL path
            String pathInfo = request.getPathInfo();
            if (pathInfo == null || pathInfo.equals("/")) {
                sendErrorResponse(response, 400, "Flight ID is required in URL path");
                return;
            }
            
            String flightId = pathInfo.substring(1); // Remove leading slash
            
            if (flightId.trim().isEmpty()) {
                sendErrorResponse(response, 400, "Flight ID cannot be empty");
                return;
            }
            
            List<Map<String, Object>> bookedSeats = getBookedSeatsByFlightId(flightId);
            
            Map<String, Object> apiResponse = new HashMap<>();
            apiResponse.put("status", "success");
            apiResponse.put("message", "Booked seats retrieved successfully");
            apiResponse.put("flight_id", flightId);
            apiResponse.put("data", bookedSeats);
            apiResponse.put("count", bookedSeats.size());
            
            String jsonResponse = objectMapper.writeValueAsString(apiResponse);
            response.getWriter().write(jsonResponse);
            
        } catch (Exception e) {
            e.printStackTrace();
            sendErrorResponse(response, 500, "Internal server error: " + e.getMessage());
        }
    }
    
    private List<Map<String, Object>> getBookedSeatsByFlightId(String flightId) throws SQLException {
        List<Map<String, Object>> bookedSeats = new ArrayList<>();
        Connection connection = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        
        try {
            connection = DatabaseUtil.getConnection();
            
            String sql = "SELECT b.booking_id, b.passenger_name, b.passenger_email, " +
                        "b.passenger_phone, b.ticket_price, b.booking_date, " +
                        "f.name as flight_name, f.source, f.destination " +
                        "FROM booking b " +
                        "JOIN flight f ON b.flight_id = f.flight_id " +
                        "WHERE b.flight_id = ? " +
                        "ORDER BY b.booking_date DESC";
            
            pstmt = connection.prepareStatement(sql);
            pstmt.setString(1, flightId);
            
            rs = pstmt.executeQuery();
            
            while (rs.next()) {
                Map<String, Object> booking = new HashMap<>();
                booking.put("booking_id", rs.getString("booking_id"));
                booking.put("passenger_name", rs.getString("passenger_name"));
                booking.put("passenger_email", rs.getString("passenger_email"));
                booking.put("passenger_phone", rs.getString("passenger_phone"));
                booking.put("ticket_price", rs.getBigDecimal("ticket_price"));
                booking.put("booking_date", rs.getTimestamp("booking_date").toString());
                booking.put("flight_name", rs.getString("flight_name"));
                booking.put("source", rs.getString("source"));
                booking.put("destination", rs.getString("destination"));
                
                bookedSeats.add(booking);
            }
            
        } finally {
            DatabaseUtil.closeResources(connection, pstmt, rs);
        }
        
        return bookedSeats;
    }
    
    private void sendErrorResponse(HttpServletResponse response, int statusCode, String message) 
            throws IOException {
        response.setStatus(statusCode);
        
        Map<String, Object> errorResponse = new HashMap<>();
        errorResponse.put("status", "error");
        errorResponse.put("message", message);
        errorResponse.put("statusCode", statusCode);
        
        String jsonResponse = objectMapper.writeValueAsString(errorResponse);
        response.getWriter().write(jsonResponse);
    }
} 