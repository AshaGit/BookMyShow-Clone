package com.moviebooking.service;

import com.moviebooking.dto.response.OfferResponse;
import com.moviebooking.dto.response.TheatreShowResponse;

import java.time.LocalDate;
import java.util.List;

public interface MovieBrowseService {

    /**
     * Browse theatres currently running a movie in a city on a given date.
     */
    List<TheatreShowResponse> getTheatresForMovie(Long movieId, String cityName, LocalDate date);

    /**
     * Get booking offers available in selected cities and theatres.
     */
    List<OfferResponse> getOffersForCityAndTheatres(String cityName, List<Long> theatreIds);
}
