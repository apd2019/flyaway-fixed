package tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.*;

public class FlightBookingTest extends BaseTest {

    @DataProvider(name = "bookingData")
    public Object[][] bookingData() {
        return new Object[][] {
            {"2024-07-01", "India", "USA", "2", "John Doe", "john.doe@email.com", "1234567890", "John Doe", "1234567890123456"},
            {"2024-07-01", "USA", "India", "1", "Jane Smith", "jane.smith@email.com", "9876543210", "Jane Smith", "9876543210987654"}
        };
    }

    @Test(dataProvider = "bookingData", description = "Test complete flight booking flow")
    public void testCompleteFlightBooking(String date, String source, String destination, String persons,
                                        String passengerName, String email, String phone,
                                        String nameOnCard, String cardNumber) {
        
        // Step 1: Navigate to search portal
        HomePage homePage = new HomePage(driver);
        SearchPortalPage searchPortalPage = homePage.clickBookFlights();
        
        // Step 2: Search for flights
        SearchResultsPage searchResultsPage = searchPortalPage.searchFlights(date, source, destination, persons);
        Assert.assertTrue(searchResultsPage.areFlightsAvailable(), "Flights should be available");
        
        // Step 3: Book a flight
        BookingDetailsPage bookingDetailsPage = searchResultsPage.bookFirstFlight();
        Assert.assertTrue(bookingDetailsPage.isPageLoaded(), "Booking details page should be loaded");
        
        // Step 4: Fill passenger details
        PaymentPage paymentPage = bookingDetailsPage.completeBookingDetails(passengerName, email, phone);
        Assert.assertTrue(paymentPage.isPageLoaded(), "Payment page should be loaded");
        
        // Step 5: Complete payment
        ThankYouPage thankYouPage = paymentPage.completePayment(nameOnCard, cardNumber);
        Assert.assertTrue(thankYouPage.isPageLoaded(), "Thank you page should be loaded");
        
        // Step 6: Verify booking confirmation
        Assert.assertTrue(thankYouPage.isBookingConfirmed(), "Booking should be confirmed");
        Assert.assertTrue(thankYouPage.getThankYouTitle().contains("Thank You"), "Thank you title should be displayed");
        Assert.assertTrue(thankYouPage.getBookingConfirmationText().contains("Your ticket has been booked"), "Booking confirmation should be displayed");
    }

    @Test(description = "Test booking details form validation")
    public void testBookingDetailsForm() {
        // Navigate to booking details page through search flow
        HomePage homePage = new HomePage(driver);
        SearchPortalPage searchPortalPage = homePage.clickBookFlights();
        SearchResultsPage searchResultsPage = searchPortalPage.searchFlights("2024-07-01", "India", "USA", "2");
        
        if (searchResultsPage.areFlightsAvailable()) {
            BookingDetailsPage bookingDetailsPage = searchResultsPage.bookFirstFlight();
            
            // Test form fields
            bookingDetailsPage.enterPassengerName("Test User");
            bookingDetailsPage.enterEmail("test@email.com");
            bookingDetailsPage.enterPhone("1234567890");
            
            Assert.assertTrue(bookingDetailsPage.isFormDisplayed(), "Booking form should be displayed");
        }
    }

    @Test(description = "Test payment form validation")
    public void testPaymentForm() {
        // Navigate to payment page through booking flow
        HomePage homePage = new HomePage(driver);
        SearchPortalPage searchPortalPage = homePage.clickBookFlights();
        SearchResultsPage searchResultsPage = searchPortalPage.searchFlights("2024-07-01", "India", "USA", "2");
        
        if (searchResultsPage.areFlightsAvailable()) {
            BookingDetailsPage bookingDetailsPage = searchResultsPage.bookFirstFlight();
            PaymentPage paymentPage = bookingDetailsPage.completeBookingDetails("Test User", "test@email.com", "1234567890");
            
            // Test payment form fields
            paymentPage.enterNameOnCard("Test User");
            paymentPage.enterCardNumber("1234567890123456");
            
            Assert.assertTrue(paymentPage.isFormDisplayed(), "Payment form should be displayed");
            Assert.assertTrue(paymentPage.getTotalFareText().contains("Total fare"), "Total fare should be displayed");
        }
    }

    @Test(description = "Test booking confirmation page elements")
    public void testBookingConfirmation() {
        // Navigate to thank you page through complete booking flow
        HomePage homePage = new HomePage(driver);
        SearchPortalPage searchPortalPage = homePage.clickBookFlights();
        SearchResultsPage searchResultsPage = searchPortalPage.searchFlights("2024-07-01", "India", "USA", "2");
        
        if (searchResultsPage.areFlightsAvailable()) {
            BookingDetailsPage bookingDetailsPage = searchResultsPage.bookFirstFlight();
            PaymentPage paymentPage = bookingDetailsPage.completeBookingDetails("Test User", "test@email.com", "1234567890");
            ThankYouPage thankYouPage = paymentPage.completePayment("Test User", "1234567890123456");
            
            // Verify all confirmation elements
            Assert.assertTrue(thankYouPage.isPrintTicketButtonDisplayed(), "Print ticket button should be displayed");
            Assert.assertNotNull(thankYouPage.getTicketSummary(), "Ticket summary should be displayed");
            Assert.assertNotNull(thankYouPage.getPassengerSummary(), "Passenger summary should be displayed");
            Assert.assertNotNull(thankYouPage.getPaymentSummary(), "Payment summary should be displayed");
            Assert.assertNotNull(thankYouPage.getTotalPaidAmount(), "Total paid amount should be displayed");
        }
    }
} 