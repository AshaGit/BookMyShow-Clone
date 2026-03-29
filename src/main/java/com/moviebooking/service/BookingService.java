package com.moviebooking.service;

import com.moviebooking.dto.request.BookTicketRequest;
import com.moviebooking.dto.request.BulkBookingRequest;
import com.moviebooking.dto.response.BookingResponse;

import java.util.List;

public interface BookingService {

    BookingResponse bookTickets(BookTicketRequest request);

    List<BookingResponse> bulkBookTickets(BulkBookingRequest request);

    BookingResponse cancelBooking(String bookingReference);

    List<BookingResponse> bulkCancelBookings(List<String> bookingReferences);

    BookingResponse getBookingByReference(String bookingReference);
}
