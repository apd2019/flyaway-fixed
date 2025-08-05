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

@WebServlet("/api/flights")
public class FlightAPI extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private ObjectMapper objectMapper = new ObjectMapper();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws IOException {
        
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        
        try {
            String date = request.getParameter("date");
            
            if (date == null || date.trim().isEmpty()) {
                sendErrorResponse(response, 400, "Date parameter is required");
                return;
            }
            
            List<Map<String, Object>> flights = getFlightsByDate(date);
            
            Map<String, Object> apiResponse = new HashMap<>();
            apiResponse.put("status", "success");
            apiResponse.put("message", "Flights retrieved successfully");
            apiResponse.put("data", flights);
            apiResponse.put("count", flights.size());
            
            String jsonResponse = objectMapper.writeValueAsString(apiResponse);
            response.getWriter().write(jsonResponse);
            
        } catch (Exception e) {
            e.printStackTrace();
            sendErrorResponse(response, 500, "Internal server error: " + e.getMessage());
        }
    }
    
    private List<Map<String, Object>> getFlightsByDate(String date) throws SQLException {
        List<Map<String, Object>> flights = new ArrayList<>();
        Connection connection = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        
        try {
            connection = DatabaseUtil.getConnection();
            
            // Get day of week from date
            String dayOfWeek = getDayOfWeek(date);
            
            String sql = "SELECT * FROM flight WHERE days LIKE ?";
            pstmt = connection.prepareStatement(sql);
            pstmt.setString(1, "%" + dayOfWeek + "%");
            
            rs = pstmt.executeQuery();
            
            while (rs.next()) {
                Map<String, Object> flight = new HashMap<>();
                flight.put("flight_id", rs.getString("flight_id"));
                flight.put("name", rs.getString("name"));
                flight.put("source", rs.getString("source"));
                flight.put("destination", rs.getString("destination"));
                flight.put("days", rs.getString("days"));
                flight.put("ticket_price", rs.getString("ticket_price"));
                flight.put("creation_time", rs.getTimestamp("creation_time").toString());
                
                flights.add(flight);
            }
            
        } finally {
            DatabaseUtil.closeResources(connection, pstmt, rs);
        }
        
        return flights;
    }
    
    private String getDayOfWeek(String date) {
        try {
            java.time.LocalDate localDate = java.time.LocalDate.parse(date);
            return localDate.getDayOfWeek().toString();
        } catch (Exception e) {
            throw new IllegalArgumentException("Invalid date format. Use YYYY-MM-DD");
        }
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