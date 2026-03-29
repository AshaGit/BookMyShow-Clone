package com.moviebooking.dto.response;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class OfferResponse {
    private String cityName;
    private String theatreName;
    private List<OfferDetail> offers;

    @Data
    @Builder
    public static class OfferDetail {
        private String offerName;
        private String description;
        private Double discountPercent;
        private String applicableCondition;
    }
}
