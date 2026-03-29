package com.moviebooking.service.impl;

import com.moviebooking.dto.request.BookTicketRequest;
import com.moviebooking.dto.request.BulkBookingRequest;
import com.moviebooking.dto.response.BookingResponse;
import com.moviebooking.entity.Booking;
import com.moviebooking.entity.Show;
import com.moviebooking.entity.ShowSeat;
import com.moviebooking.enums.BookingStatus;
import com.moviebooking.enums.SeatStatus;
import com.moviebooking.exception.ResourceNotFoundException;
import com.moviebooking.exception.SeatNotAvailableException;
import com.moviebooking.repository.BookingRepository;
import com.moviebooking.repository.ShowRepository;
import com.moviebooking.repository.ShowSeatRepository;
import com.moviebooking.service.BookingService;
import com.moviebooking.service.strategy.PricingStrategy;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class BookingServiceImpl implements BookingService {

    private final ShowRepository showRepository;
    private final ShowSeatRepository showSeatRepository;
    private final BookingRepository bookingRepository;
    private final List<PricingStrategy> pricingStrategies;

    @Override
    public BookingResponse bookTickets(BookTicketRequest request) {
        Show show = showRepository.findById(request.getShowId())
                .orElseThrow(() -> new ResourceNotFoundException("Show not found: " + request.getShowId()));

        List<ShowSeat> showSeats = showSeatRepository.findByShowIdAndSeatIds(
                request.getShowId(), request.getSeatIds());

        if (showSeats.size() != request.getSeatIds().size()) {
            throw new ResourceNotFoundException("Some seats not found for this show");
        }

        // Check seat availability
        List<ShowSeat> unavailableSeats = showSeats.stream()
                .filter(ss -> ss.getStatus() != SeatStatus.AVAILABLE)
                .collect(Collectors.toList());

        if (!unavailableSeats.isEmpty()) {
            String seatNumbers = unavailableSeats.stream()
                    .map(ss -> ss.getSeat().getSeatNumber())
                    .collect(Collectors.joining(", "));
            throw new SeatNotAvailableException("Seats not available: " + seatNumbers);
        }

        // Calculate pricing with discount strategies
        double totalAmount = showSeats.stream().mapToDouble(ShowSeat::getPrice).sum();
        int ticketCount = showSeats.size();

        double totalDiscount = 0;
        StringBuilder discountDesc = new StringBuilder();

        for (PricingStrategy strategy : pricingStrategies) {
            if (strategy.isApplicable(show, ticketCount)) {
                double discount = strategy.calculateDiscount(totalAmount, show, ticketCount);
                totalDiscount += discount;
                if (discountDesc.length() > 0) {
                    discountDesc.append(" + ");
                }
                discountDesc.append(strategy.getDescription());
            }
        }

        // Cap discount at total amount
        totalDiscount = Math.min(totalDiscount, totalAmount);
        double finalAmount = totalAmount - totalDiscount;

        // Mark seats as booked
        showSeats.forEach(ss -> ss.setStatus(SeatStatus.BOOKED));
        showSeatRepository.saveAll(showSeats);

        // Create booking
        Booking booking = Booking.builder()
                .bookingReference(UUID.randomUUID().toString().substring(0, 8).toUpperCase())
                .show(show)
                .customerName(request.getCustomerName())
                .customerEmail(request.getCustomerEmail())
                .customerPhone(request.getCustomerPhone())
                .bookedSeats(showSeats)
                .totalAmount(totalAmount)
                .discountAmount(totalDiscount)
                .finalAmount(finalAmount)
                .status(BookingStatus.CONFIRMED)
                .bookingTime(LocalDateTime.now())
                .build();

        booking = bookingRepository.save(booking);
        return mapToBookingResponse(booking, discountDesc.toString());
    }

    @Override
    public List<BookingResponse> bulkBookTickets(BulkBookingRequest request) {
        return request.getBookings().stream()
                .map(this::bookTickets)
                .collect(Collectors.toList());
    }

    @Override
    public BookingResponse cancelBooking(String bookingReference) {
        Booking booking = bookingRepository.findByBookingReference(bookingReference)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found: " + bookingReference));

        if (booking.getStatus() == BookingStatus.CANCELLED) {
            throw new IllegalArgumentException("Booking is already cancelled");
        }

        // Release seats
        booking.getBookedSeats().forEach(ss -> ss.setStatus(SeatStatus.AVAILABLE));
        showSeatRepository.saveAll(booking.getBookedSeats());

        booking.setStatus(BookingStatus.CANCELLED);
        booking.setCancellationTime(LocalDateTime.now());
        booking = bookingRepository.save(booking);

        return mapToBookingResponse(booking, null);
    }

    @Override
    public List<BookingResponse> bulkCancelBookings(List<String> bookingReferences) {
        return bookingReferences.stream()
                .map(this::cancelBooking)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public BookingResponse getBookingByReference(String bookingReference) {
        Booking booking = bookingRepository.findByBookingReference(bookingReference)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found: " + bookingReference));
        return mapToBookingResponse(booking, null);
    }

    private BookingResponse mapToBookingResponse(Booking booking, String discountDescription) {
        Show show = booking.getShow();
        return BookingResponse.builder()
                .bookingId(booking.getId())
                .bookingReference(booking.getBookingReference())
                .movieTitle(show.getMovie().getTitle())
                .theatreName(show.getScreen().getTheatre().getName())
                .screenName(show.getScreen().getName())
                .showDate(show.getShowDate().toString())
                .showTime(show.getStartTime().toString())
                .seatNumbers(booking.getBookedSeats().stream()
                        .map(ss -> ss.getSeat().getSeatNumber())
                        .collect(Collectors.toList()))
                .totalAmount(booking.getTotalAmount())
                .discountAmount(booking.getDiscountAmount())
                .finalAmount(booking.getFinalAmount())
                .discountDescription(discountDescription)
                .status(booking.getStatus())
                .bookingTime(booking.getBookingTime().toString())
                .build();
    }
}
