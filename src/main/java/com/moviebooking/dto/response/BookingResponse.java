package com.moviebooking.dto.response;

import com.moviebooking.enums.BookingStatus;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class BookingResponse {
    private Long bookingId;
    private String bookingReference;
    private String movieTitle;
    private String theatreName;
    private String screenName;
    private String showDate;
    private String showTime;
    private List<String> seatNumbers;
    private Double totalAmount;
    private Double discountAmount;
    private Double finalAmount;
    private String discountDescription;
    private BookingStatus status;
    private String bookingTime;
}
