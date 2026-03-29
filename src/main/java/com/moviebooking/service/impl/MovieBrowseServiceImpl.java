package com.moviebooking.service.impl;

import com.moviebooking.dto.response.OfferResponse;
import com.moviebooking.dto.response.TheatreShowResponse;
import com.moviebooking.entity.City;
import com.moviebooking.entity.Show;
import com.moviebooking.entity.Theatre;
import com.moviebooking.enums.SeatStatus;
import com.moviebooking.exception.ResourceNotFoundException;
import com.moviebooking.repository.CityRepository;
import com.moviebooking.repository.ShowRepository;
import com.moviebooking.repository.ShowSeatRepository;
import com.moviebooking.repository.TheatreRepository;
import com.moviebooking.service.MovieBrowseService;
import com.moviebooking.service.strategy.PricingStrategy;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class MovieBrowseServiceImpl implements MovieBrowseService {

    private final ShowRepository showRepository;
    private final ShowSeatRepository showSeatRepository;
    private final CityRepository cityRepository;
    private final TheatreRepository theatreRepository;
    private final List<PricingStrategy> pricingStrategies;

    @Override
    public List<TheatreShowResponse> getTheatresForMovie(Long movieId, String cityName, LocalDate date) {
        List<Show> shows = showRepository.findByMovieIdAndCityAndDate(movieId, cityName, date);

        // Group shows by theatre
        Map<Long, List<Show>> showsByTheatre = shows.stream()
                .collect(Collectors.groupingBy(s -> s.getScreen().getTheatre().getId()));

        return showsByTheatre.entrySet().stream()
                .map(entry -> {
                    Theatre theatre = entry.getValue().get(0).getScreen().getTheatre();
                    List<TheatreShowResponse.ShowDetail> showDetails = entry.getValue().stream()
                            .map(this::mapToShowDetail)
                            .collect(Collectors.toList());

                    return TheatreShowResponse.builder()
                            .theatreId(theatre.getId())
                            .theatreName(theatre.getName())
                            .address(theatre.getAddress())
                            .cityName(theatre.getCity().getName())
                            .shows(showDetails)
                            .build();
                })
                .collect(Collectors.toList());
    }

    @Override
    public List<OfferResponse> getOffersForCityAndTheatres(String cityName, List<Long> theatreIds) {
        City city = cityRepository.findByNameIgnoreCase(cityName)
                .orElseThrow(() -> new ResourceNotFoundException("City not found: " + cityName));

        List<Theatre> theatres;
        if (theatreIds != null && !theatreIds.isEmpty()) {
            theatres = theatreRepository.findByCityId(city.getId()).stream()
                    .filter(t -> theatreIds.contains(t.getId()))
                    .collect(Collectors.toList());
        } else {
            theatres = theatreRepository.findByCityId(city.getId());
        }

        List<OfferResponse> result = new ArrayList<>();
        for (Theatre theatre : theatres) {
            List<OfferResponse.OfferDetail> offers = new ArrayList<>();
            for (PricingStrategy strategy : pricingStrategies) {
                offers.add(OfferResponse.OfferDetail.builder()
                        .offerName(strategy.getClass().getSimpleName()
                                .replace("Strategy", "")
                                .replaceAll("([A-Z])", " $1").trim())
                        .description(strategy.getDescription())
                        .build());
            }
            result.add(OfferResponse.builder()
                    .cityName(city.getName())
                    .theatreName(theatre.getName())
                    .offers(offers)
                    .build());
        }
        return result;
    }

    private TheatreShowResponse.ShowDetail mapToShowDetail(Show show) {
        long availableSeats = showSeatRepository.countByShowIdAndStatus(show.getId(), SeatStatus.AVAILABLE);
        Double minPrice = showSeatRepository.findMinPriceByShowId(show.getId());
        Double maxPrice = showSeatRepository.findMaxPriceByShowId(show.getId());

        return TheatreShowResponse.ShowDetail.builder()
                .showId(show.getId())
                .screenName(show.getScreen().getName())
                .startTime(show.getStartTime().toString())
                .endTime(show.getEndTime().toString())
                .availableSeats((int) availableSeats)
                .minPrice(minPrice)
                .maxPrice(maxPrice)
                .build();
    }
}
