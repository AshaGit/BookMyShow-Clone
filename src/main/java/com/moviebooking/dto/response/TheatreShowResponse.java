package com.moviebooking.dto.response;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class TheatreShowResponse {
    private Long theatreId;
    private String theatreName;
    private String address;
    private String cityName;
    private List<ShowDetail> shows;

    @Data
    @Builder
    public static class ShowDetail {
        private Long showId;
        private String screenName;
        private String startTime;
        private String endTime;
        private Integer availableSeats;
        private Double minPrice;
        private Double maxPrice;
    }
}
