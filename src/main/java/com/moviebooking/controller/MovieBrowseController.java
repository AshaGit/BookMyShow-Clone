package com.moviebooking.controller;

import com.moviebooking.dto.response.ApiResponse;
import com.moviebooking.dto.response.OfferResponse;
import com.moviebooking.dto.response.TheatreShowResponse;
import com.moviebooking.service.MovieBrowseService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/v1/browse")
@RequiredArgsConstructor
@Tag(name = "Movie Browse", description = "B2C - Browse movies, theatres, and offers")
public class MovieBrowseController {

    private final MovieBrowseService movieBrowseService;

    @Operation(summary = "Browse theatres running a movie in a city on a given date")
    @GetMapping("/theatres")
    public ResponseEntity<ApiResponse<List<TheatreShowResponse>>> getTheatresForMovie(
            @RequestParam Long movieId,
            @RequestParam String city,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {

        List<TheatreShowResponse> response = movieBrowseService.getTheatresForMovie(movieId, city, date);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @Operation(summary = "Get booking offers for a city and optional theatre filter")
    @GetMapping("/offers")
    public ResponseEntity<ApiResponse<List<OfferResponse>>> getOffers(
            @RequestParam String city,
            @RequestParam(required = false) List<Long> theatreIds) {

        List<OfferResponse> response = movieBrowseService.getOffersForCityAndTheatres(city, theatreIds);
        return ResponseEntity.ok(ApiResponse.success(response));
    }
}
