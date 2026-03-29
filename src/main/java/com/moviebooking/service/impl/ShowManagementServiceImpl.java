package com.moviebooking.service.impl;

import com.moviebooking.dto.request.CreateShowRequest;
import com.moviebooking.dto.request.UpdateSeatInventoryRequest;
import com.moviebooking.dto.request.UpdateShowRequest;
import com.moviebooking.dto.response.ShowResponse;
import com.moviebooking.entity.*;
import com.moviebooking.enums.SeatStatus;
import com.moviebooking.exception.ResourceNotFoundException;
import com.moviebooking.repository.*;
import com.moviebooking.service.ShowManagementService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class ShowManagementServiceImpl implements ShowManagementService {

    private final ShowRepository showRepository;
    private final MovieRepository movieRepository;
    private final ScreenRepository screenRepository;
    private final SeatRepository seatRepository;
    private final ShowSeatRepository showSeatRepository;

    @Override
    public ShowResponse createShow(CreateShowRequest request) {
        Movie movie = movieRepository.findById(request.getMovieId())
                .orElseThrow(() -> new ResourceNotFoundException("Movie not found: " + request.getMovieId()));

        Screen screen = screenRepository.findById(request.getScreenId())
                .orElseThrow(() -> new ResourceNotFoundException("Screen not found: " + request.getScreenId()));

        // Check for time conflicts
        List<Show> existingShows = showRepository.findByScreenIdAndShowDate(
                request.getScreenId(), request.getShowDate());
        for (Show existing : existingShows) {
            if (request.getStartTime().isBefore(existing.getEndTime()) &&
                request.getEndTime().isAfter(existing.getStartTime())) {
                throw new IllegalArgumentException(
                        "Time conflict with existing show: " + existing.getId());
            }
        }

        Show show = Show.builder()
                .movie(movie)
                .screen(screen)
                .showDate(request.getShowDate())
                .startTime(request.getStartTime())
                .endTime(request.getEndTime())
                .build();

        show = showRepository.save(show);

        // Auto-create show seats from screen's seat inventory
        List<Seat> seats = seatRepository.findByScreenId(screen.getId());
        Show finalShow = show;
        List<ShowSeat> showSeats = seats.stream()
                .map(seat -> ShowSeat.builder()
                        .show(finalShow)
                        .seat(seat)
                        .status(SeatStatus.AVAILABLE)
                        .price(seat.getBasePrice())
                        .build())
                .collect(Collectors.toList());

        showSeatRepository.saveAll(showSeats);

        return mapToShowResponse(show, (long) showSeats.size(), (long) showSeats.size());
    }

    @Override
    public ShowResponse updateShow(Long showId, UpdateShowRequest request) {
        Show show = showRepository.findById(showId)
                .orElseThrow(() -> new ResourceNotFoundException("Show not found: " + showId));

        if (request.getShowDate() != null) {
            show.setShowDate(request.getShowDate());
        }
        if (request.getStartTime() != null) {
            show.setStartTime(request.getStartTime());
        }
        if (request.getEndTime() != null) {
            show.setEndTime(request.getEndTime());
        }

        show = showRepository.save(show);
        long total = showSeatRepository.findByShowId(showId).size();
        long available = showSeatRepository.countByShowIdAndStatus(showId, SeatStatus.AVAILABLE);
        return mapToShowResponse(show, total, available);
    }

    @Override
    public void deleteShow(Long showId) {
        Show show = showRepository.findById(showId)
                .orElseThrow(() -> new ResourceNotFoundException("Show not found: " + showId));

        // Check if there are any confirmed bookings
        long bookedSeats = showSeatRepository.countByShowIdAndStatus(showId, SeatStatus.BOOKED);
        if (bookedSeats > 0) {
            throw new IllegalArgumentException(
                    "Cannot delete show with " + bookedSeats + " booked seats. Cancel bookings first.");
        }

        showRepository.delete(show);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ShowResponse> getShowsForTheatre(Long theatreId, LocalDate date) {
        List<Show> shows = showRepository.findByScreenTheatreIdAndShowDate(theatreId, date);
        return shows.stream()
                .map(show -> {
                    long total = showSeatRepository.findByShowId(show.getId()).size();
                    long available = showSeatRepository.countByShowIdAndStatus(show.getId(), SeatStatus.AVAILABLE);
                    return mapToShowResponse(show, total, available);
                })
                .collect(Collectors.toList());
    }

    @Override
    public void updateSeatInventory(UpdateSeatInventoryRequest request) {
        Show show = showRepository.findById(request.getShowId())
                .orElseThrow(() -> new ResourceNotFoundException("Show not found: " + request.getShowId()));

        for (UpdateSeatInventoryRequest.SeatUpdate update : request.getSeatUpdates()) {
            ShowSeat showSeat = showSeatRepository.findByShowIdAndSeatIds(
                            show.getId(), List.of(update.getSeatId()))
                    .stream().findFirst()
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Seat not found for show: " + update.getSeatId()));

            if (showSeat.getStatus() == SeatStatus.BOOKED) {
                throw new IllegalArgumentException(
                        "Cannot update seat " + showSeat.getSeat().getSeatNumber() + " - already booked");
            }

            showSeat.setStatus(update.getStatus());
            if (update.getPrice() != null) {
                showSeat.setPrice(update.getPrice());
            }
            showSeatRepository.save(showSeat);
        }
    }

    private ShowResponse mapToShowResponse(Show show, long totalSeats, long availableSeats) {
        return ShowResponse.builder()
                .showId(show.getId())
                .movieTitle(show.getMovie().getTitle())
                .screenName(show.getScreen().getName())
                .theatreName(show.getScreen().getTheatre().getName())
                .showDate(show.getShowDate().toString())
                .startTime(show.getStartTime().toString())
                .endTime(show.getEndTime().toString())
                .totalSeats((int) totalSeats)
                .availableSeats((int) availableSeats)
                .build();
    }
}
