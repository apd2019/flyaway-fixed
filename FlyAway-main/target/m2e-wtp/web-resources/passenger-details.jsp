<%@ page import="model.Booking" %>
<%
    // Get passenger details from the form
    String passengerName = request.getParameter("pname");
    String passengerEmail = request.getParameter("email");
    String passengerPhone = request.getParameter("phone");
    
    // Store in Booking model
    Booking.passenger_name = passengerName;
    Booking.passenger_email = passengerEmail;
    Booking.passenger_phone = passengerPhone;
    
    // Validate passenger details
    if (passengerName == null || passengerName.trim().isEmpty() ||
        passengerEmail == null || passengerEmail.trim().isEmpty() ||
        passengerPhone == null || passengerPhone.trim().isEmpty()) {
        out.println("Please enter valid passenger details");
        out.println("<br><a href='javascript:history.back()'>Go Back</a>");
    } else {
        // Forward to payment.jsp
        response.sendRedirect("payment.jsp");
    }
%> 