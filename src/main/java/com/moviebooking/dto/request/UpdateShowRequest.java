package com.moviebooking.dto.request;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
public class UpdateShowRequest {
    private LocalDate showDate;
    private LocalTime startTime;
    private LocalTime endTime;
}
