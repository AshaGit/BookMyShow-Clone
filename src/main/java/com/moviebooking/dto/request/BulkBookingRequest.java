package com.moviebooking.dto.request;

import javax.validation.Valid;
import javax.validation.constraints.NotEmpty;
import lombok.Data;

import java.util.List;

@Data
public class BulkBookingRequest {

    @NotEmpty(message = "At least one booking is required")
    @Valid
    private List<BookTicketRequest> bookings;
}
