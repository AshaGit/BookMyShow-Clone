package com.moviebooking.dto.request;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

@Data
public class BookTicketRequest {

    @NotNull(message = "Show ID is required")
    private Long showId;

    @NotBlank(message = "Customer name is required")
    private String customerName;

    @Email(message = "Valid email is required")
    private String customerEmail;

    private String customerPhone;

    @NotEmpty(message = "At least one seat must be selected")
    private List<Long> seatIds;
}
