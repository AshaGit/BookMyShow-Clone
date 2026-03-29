package com.moviebooking.service;

import com.moviebooking.dto.request.CreateShowRequest;
import com.moviebooking.dto.request.UpdateSeatInventoryRequest;
import com.moviebooking.dto.request.UpdateShowRequest;
import com.moviebooking.dto.response.ShowResponse;

import java.time.LocalDate;
import java.util.List;

public interface ShowManagementService {

    ShowResponse createShow(CreateShowRequest request);

    ShowResponse updateShow(Long showId, UpdateShowRequest request);

    void deleteShow(Long showId);

    List<ShowResponse> getShowsForTheatre(Long theatreId, LocalDate date);

    void updateSeatInventory(UpdateSeatInventoryRequest request);
}
