package com.moviebooking.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ShowResponse {
    private Long showId;
    private String movieTitle;
    private String screenName;
    private String theatreName;
    private String showDate;
    private String startTime;
    private String endTime;
    private Integer totalSeats;
    private Integer availableSeats;
}
