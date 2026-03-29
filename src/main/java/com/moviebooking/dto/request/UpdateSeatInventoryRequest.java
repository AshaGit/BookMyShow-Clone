package com.moviebooking.dto.request;

import com.moviebooking.enums.SeatStatus;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

@Data
public class UpdateSeatInventoryRequest {

    @NotNull(message = "Show ID is required")
    private Long showId;

    @NotEmpty(message = "Seat updates are required")
    private List<SeatUpdate> seatUpdates;

    @Data
    public static class SeatUpdate {
        @NotNull
        private Long seatId;

        @NotNull
        private SeatStatus status;

        private Double price;
    }
}
