package com.moviebooking.service;

import com.moviebooking.dto.request.BookTicketRequest;
import com.moviebooking.dto.response.BookingResponse;
import com.moviebooking.dto.response.TheatreShowResponse;
import com.moviebooking.enums.BookingStatus;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

import com.moviebooking.dto.response.OfferResponse;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class BookingServiceTest {

    @Autowired
    private BookingService bookingService;

    @Autowired
    private MovieBrowseService movieBrowseService;

    @Test
    void testBrowseTheatresForMovie() {
        // Browse Inception shows in Mumbai today
        List<TheatreShowResponse> theatres = movieBrowseService.getTheatresForMovie(
                1L, "Mumbai", LocalDate.now());

        assertFalse(theatres.isEmpty(), "Should find theatres running Inception in Mumbai");

        TheatreShowResponse pvr = theatres.stream()
                .filter(t -> t.getTheatreName().contains("PVR"))
                .findFirst()
                .orElse(null);
        assertNotNull(pvr, "PVR Phoenix should be in the list");
        assertFalse(pvr.getShows().isEmpty(), "PVR should have shows");

        // Verify show details
        pvr.getShows().forEach(show -> {
            assertNotNull(show.getShowId());
            assertNotNull(show.getStartTime());
            assertTrue(show.getAvailableSeats() > 0, "Should have available seats");
        });
    }

    @Test
    void testBookTicketsWithNoDiscount() {
        // Book 2 regular seats for morning show (no discount applies)
        BookTicketRequest request = new BookTicketRequest();
        request.setShowId(1L); // 10:00 AM show
        request.setCustomerName("John Doe");
        request.setCustomerEmail("john@example.com");
        request.setSeatIds(List.of(1L, 2L)); // A1, A2 - Regular @200 each

        BookingResponse response = bookingService.bookTickets(request);

        assertNotNull(response.getBookingReference());
        assertEquals(BookingStatus.CONFIRMED, response.getStatus());
        assertEquals(400.0, response.getTotalAmount()); // 200 * 2
        assertEquals(0.0, response.getDiscountAmount()); // No discount for 2 tickets, morning show
        assertEquals(400.0, response.getFinalAmount());
        assertEquals(2, response.getSeatNumbers().size());
    }

    @Test
    void testBookTicketsWithThirdTicketDiscount() {
        // Book 3 regular seats for morning show (50% off on 3rd ticket)
        BookTicketRequest request = new BookTicketRequest();
        request.setShowId(1L); // 10:00 AM show
        request.setCustomerName("Jane Doe");
        request.setCustomerEmail("jane@example.com");
        request.setSeatIds(List.of(1L, 2L, 3L)); // A1, A2, A3 - Regular @200 each

        BookingResponse response = bookingService.bookTickets(request);

        assertEquals(600.0, response.getTotalAmount()); // 200 * 3
        // Third ticket discount: 1 discounted ticket * 200 avg * 50% = 100
        assertEquals(100.0, response.getDiscountAmount());
        assertEquals(500.0, response.getFinalAmount());
    }

    @Test
    void testBookTicketsWithAfternoonDiscount() {
        // Book 2 seats for afternoon show (20% off)
        BookTicketRequest request = new BookTicketRequest();
        request.setShowId(2L); // 2:00 PM show (afternoon)
        request.setCustomerName("Bob Smith");
        request.setCustomerEmail("bob@example.com");
        request.setSeatIds(List.of(1L, 2L)); // A1, A2 - Regular @200 each

        BookingResponse response = bookingService.bookTickets(request);

        assertEquals(400.0, response.getTotalAmount()); // 200 * 2
        // Afternoon discount: 400 * 20% = 80
        assertEquals(80.0, response.getDiscountAmount());
        assertEquals(320.0, response.getFinalAmount());
    }

    @Test
    void testBookTicketsWithBothDiscounts() {
        // Book 3 seats for afternoon show (both discounts apply)
        BookTicketRequest request = new BookTicketRequest();
        request.setShowId(2L); // 2:00 PM show (afternoon)
        request.setCustomerName("Alice Wonder");
        request.setCustomerEmail("alice@example.com");
        request.setSeatIds(List.of(1L, 2L, 3L)); // A1, A2, A3 - Regular @200 each

        BookingResponse response = bookingService.bookTickets(request);

        assertEquals(600.0, response.getTotalAmount()); // 200 * 3
        // Third ticket discount: 1 * 200 * 50% = 100
        // Afternoon discount: 600 * 20% = 120
        // Total discount: 220
        assertEquals(220.0, response.getDiscountAmount());
        assertEquals(380.0, response.getFinalAmount());
    }

    @Test
    void testCancelBooking() {
        // First book
        BookTicketRequest request = new BookTicketRequest();
        request.setShowId(1L);
        request.setCustomerName("Cancel Test");
        request.setCustomerEmail("cancel@example.com");
        request.setSeatIds(List.of(1L));

        BookingResponse booking = bookingService.bookTickets(request);
        assertEquals(BookingStatus.CONFIRMED, booking.getStatus());

        // Then cancel
        BookingResponse cancelled = bookingService.cancelBooking(booking.getBookingReference());
        assertEquals(BookingStatus.CANCELLED, cancelled.getStatus());
    }

    @Test
    void testGetOffers() {
        List<OfferResponse> offers = movieBrowseService.getOffersForCityAndTheatres("Mumbai", null);
        assertFalse(offers.isEmpty());
        // Should have offers for each theatre in Mumbai
        offers.forEach(offer -> {
            assertEquals("Mumbai", offer.getCityName());
            assertFalse(offer.getOffers().isEmpty(), "Each theatre should list available offers");
        });
    }
}
