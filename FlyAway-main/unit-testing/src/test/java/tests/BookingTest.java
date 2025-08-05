package tests;

import model.Booking;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class BookingTest {

    @BeforeMethod
    public void setUp() {
        // Reset static variables before each test
        Booking.flight_booking_id = null;
        Booking.flight_name = null;
        Booking.passenger_name = null;
        Booking.passenger_email = null;
        Booking.passenger_phone = null;
        Booking.ticket_price = 0;
        Booking.name_on_card = null;
        Booking.card_details = null;
    }

    @Test(description = "Test booking ID assignment")
    public void testBookingIdAssignment() {
        // Arrange & Act
        Booking.flight_booking_id = "FL001";

        // Assert
        Assert.assertEquals(Booking.flight_booking_id, "FL001", "Flight booking ID should be set correctly");
    }

    @Test(description = "Test flight name assignment")
    public void testFlightNameAssignment() {
        // Arrange & Act
        Booking.flight_name = "AIR India";

        // Assert
        Assert.assertEquals(Booking.flight_name, "AIR India", "Flight name should be set correctly");
    }

    @Test(description = "Test passenger name assignment")
    public void testPassengerNameAssignment() {
        // Arrange & Act
        Booking.passenger_name = "John Doe";

        // Assert
        Assert.assertEquals(Booking.passenger_name, "John Doe", "Passenger name should be set correctly");
    }

    @Test(description = "Test passenger email assignment")
    public void testPassengerEmailAssignment() {
        // Arrange & Act
        Booking.passenger_email = "john.doe@email.com";

        // Assert
        Assert.assertEquals(Booking.passenger_email, "john.doe@email.com", "Passenger email should be set correctly");
    }

    @Test(description = "Test passenger phone assignment")
    public void testPassengerPhoneAssignment() {
        // Arrange & Act
        Booking.passenger_phone = "1234567890";

        // Assert
        Assert.assertEquals(Booking.passenger_phone, "1234567890", "Passenger phone should be set correctly");
    }

    @Test(description = "Test ticket price assignment")
    public void testTicketPriceAssignment() {
        // Arrange & Act
        Booking.ticket_price = 43000;

        // Assert
        Assert.assertEquals(Booking.ticket_price, 43000, "Ticket price should be set correctly");
    }

    @Test(description = "Test name on card assignment")
    public void testNameOnCardAssignment() {
        // Arrange & Act
        Booking.name_on_card = "John Doe";

        // Assert
        Assert.assertEquals(Booking.name_on_card, "John Doe", "Name on card should be set correctly");
    }

    @Test(description = "Test card details assignment")
    public void testCardDetailsAssignment() {
        // Arrange & Act
        Booking.card_details = "1234567890123456";

        // Assert
        Assert.assertEquals(Booking.card_details, "1234567890123456", "Card details should be set correctly");
    }

    @Test(description = "Test complete booking data assignment")
    public void testCompleteBookingDataAssignment() {
        // Arrange & Act
        Booking.flight_booking_id = "FL001";
        Booking.flight_name = "AIR India";
        Booking.passenger_name = "John Doe";
        Booking.passenger_email = "john.doe@email.com";
        Booking.passenger_phone = "1234567890";
        Booking.ticket_price = 43000;
        Booking.name_on_card = "John Doe";
        Booking.card_details = "1234567890123456";

        // Assert
        Assert.assertEquals(Booking.flight_booking_id, "FL001", "Flight booking ID should be set correctly");
        Assert.assertEquals(Booking.flight_name, "AIR India", "Flight name should be set correctly");
        Assert.assertEquals(Booking.passenger_name, "John Doe", "Passenger name should be set correctly");
        Assert.assertEquals(Booking.passenger_email, "john.doe@email.com", "Passenger email should be set correctly");
        Assert.assertEquals(Booking.passenger_phone, "1234567890", "Passenger phone should be set correctly");
        Assert.assertEquals(Booking.ticket_price, 43000, "Ticket price should be set correctly");
        Assert.assertEquals(Booking.name_on_card, "John Doe", "Name on card should be set correctly");
        Assert.assertEquals(Booking.card_details, "1234567890123456", "Card details should be set correctly");
    }

    @Test(description = "Test null value assignments")
    public void testNullValueAssignments() {
        // Arrange & Act
        Booking.flight_booking_id = null;
        Booking.flight_name = null;
        Booking.passenger_name = null;
        Booking.passenger_email = null;
        Booking.passenger_phone = null;
        Booking.name_on_card = null;
        Booking.card_details = null;

        // Assert
        Assert.assertNull(Booking.flight_booking_id, "Flight booking ID should be null");
        Assert.assertNull(Booking.flight_name, "Flight name should be null");
        Assert.assertNull(Booking.passenger_name, "Passenger name should be null");
        Assert.assertNull(Booking.passenger_email, "Passenger email should be null");
        Assert.assertNull(Booking.passenger_phone, "Passenger phone should be null");
        Assert.assertNull(Booking.name_on_card, "Name on card should be null");
        Assert.assertNull(Booking.card_details, "Card details should be null");
    }

    @Test(description = "Test empty string assignments")
    public void testEmptyStringAssignments() {
        // Arrange & Act
        Booking.flight_booking_id = "";
        Booking.flight_name = "";
        Booking.passenger_name = "";
        Booking.passenger_email = "";
        Booking.passenger_phone = "";
        Booking.name_on_card = "";
        Booking.card_details = "";

        // Assert
        Assert.assertEquals(Booking.flight_booking_id, "", "Flight booking ID should be empty string");
        Assert.assertEquals(Booking.flight_name, "", "Flight name should be empty string");
        Assert.assertEquals(Booking.passenger_name, "", "Passenger name should be empty string");
        Assert.assertEquals(Booking.passenger_email, "", "Passenger email should be empty string");
        Assert.assertEquals(Booking.passenger_phone, "", "Passenger phone should be empty string");
        Assert.assertEquals(Booking.name_on_card, "", "Name on card should be empty string");
        Assert.assertEquals(Booking.card_details, "", "Card details should be empty string");
    }

    @Test(description = "Test ticket price with zero value")
    public void testTicketPriceZero() {
        // Arrange & Act
        Booking.ticket_price = 0;

        // Assert
        Assert.assertEquals(Booking.ticket_price, 0, "Ticket price should be zero");
    }

    @Test(description = "Test ticket price with negative value")
    public void testTicketPriceNegative() {
        // Arrange & Act
        Booking.ticket_price = -100;

        // Assert
        Assert.assertEquals(Booking.ticket_price, -100, "Ticket price should handle negative values");
    }

    @Test(description = "Test ticket price with large value")
    public void testTicketPriceLarge() {
        // Arrange & Act
        Booking.ticket_price = 999999;

        // Assert
        Assert.assertEquals(Booking.ticket_price, 999999, "Ticket price should handle large values");
    }
} 