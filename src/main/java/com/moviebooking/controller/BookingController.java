package com.moviebooking.controller;

import com.moviebooking.dto.request.BookTicketRequest;
import com.moviebooking.dto.request.BulkBookingRequest;
import com.moviebooking.dto.response.ApiResponse;
import com.moviebooking.dto.response.BookingResponse;
import com.moviebooking.service.BookingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import javax.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/bookings")
@RequiredArgsConstructor
@Tag(name = "Booking", description = "B2C - Book and manage movie tickets")
public class BookingController {

    private final BookingService bookingService;

    @Operation(summary = "Book movie tickets")
    @PostMapping
    public ResponseEntity<ApiResponse<BookingResponse>> bookTickets(
            @Valid @RequestBody BookTicketRequest request) {
        BookingResponse response = bookingService.bookTickets(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Booking confirmed", response));
    }

    @Operation(summary = "Bulk book tickets for multiple bookings")
    @PostMapping("/bulk")
    public ResponseEntity<ApiResponse<List<BookingResponse>>> bulkBook(
            @Valid @RequestBody BulkBookingRequest request) {
        List<BookingResponse> response = bookingService.bulkBookTickets(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Bulk booking completed", response));
    }

    @Operation(summary = "Get booking details by reference")
    @GetMapping("/{bookingReference}")
    public ResponseEntity<ApiResponse<BookingResponse>> getBooking(
            @PathVariable String bookingReference) {
        BookingResponse response = bookingService.getBookingByReference(bookingReference);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @Operation(summary = "Cancel a booking")
    @PostMapping("/{bookingReference}/cancel")
    public ResponseEntity<ApiResponse<BookingResponse>> cancelBooking(
            @PathVariable String bookingReference) {
        BookingResponse response = bookingService.cancelBooking(bookingReference);
        return ResponseEntity.ok(ApiResponse.success("Booking cancelled", response));
    }

    @Operation(summary = "Bulk cancel bookings")
    @PostMapping("/bulk-cancel")
    public ResponseEntity<ApiResponse<List<BookingResponse>>> bulkCancel(
            @RequestBody List<String> bookingReferences) {
        List<BookingResponse> response = bookingService.bulkCancelBookings(bookingReferences);
        return ResponseEntity.ok(ApiResponse.success("Bulk cancellation completed", response));
    }
}
