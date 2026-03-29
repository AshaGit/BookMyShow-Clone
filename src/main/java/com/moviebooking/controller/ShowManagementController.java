package com.moviebooking.controller;

import com.moviebooking.dto.request.CreateShowRequest;
import com.moviebooking.dto.request.UpdateSeatInventoryRequest;
import com.moviebooking.dto.request.UpdateShowRequest;
import com.moviebooking.dto.response.ApiResponse;
import com.moviebooking.dto.response.ShowResponse;
import com.moviebooking.service.ShowManagementService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import javax.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/v1/shows")
@RequiredArgsConstructor
@Tag(name = "Show Management", description = "B2B - Theatre partners manage shows and seat inventory")
public class ShowManagementController {

    private final ShowManagementService showManagementService;

    @Operation(summary = "Create a new show for a screen")
    @PostMapping
    public ResponseEntity<ApiResponse<ShowResponse>> createShow(
            @Valid @RequestBody CreateShowRequest request) {
        ShowResponse response = showManagementService.createShow(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Show created", response));
    }

    @Operation(summary = "Update show timings")
    @PutMapping("/{showId}")
    public ResponseEntity<ApiResponse<ShowResponse>> updateShow(
            @PathVariable Long showId,
            @Valid @RequestBody UpdateShowRequest request) {
        ShowResponse response = showManagementService.updateShow(showId, request);
        return ResponseEntity.ok(ApiResponse.success("Show updated", response));
    }

    @Operation(summary = "Delete a show")
    @DeleteMapping("/{showId}")
    public ResponseEntity<ApiResponse<Void>> deleteShow(@PathVariable Long showId) {
        showManagementService.deleteShow(showId);
        return ResponseEntity.ok(ApiResponse.success("Show deleted", null));
    }

    @Operation(summary = "Get all shows for a theatre on a date")
    @GetMapping("/theatre/{theatreId}")
    public ResponseEntity<ApiResponse<List<ShowResponse>>> getShows(
            @PathVariable Long theatreId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        List<ShowResponse> response = showManagementService.getShowsForTheatre(theatreId, date);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @Operation(summary = "Update seat inventory (status and pricing) for a show")
    @PutMapping("/seats/inventory")
    public ResponseEntity<ApiResponse<Void>> updateSeatInventory(
            @Valid @RequestBody UpdateSeatInventoryRequest request) {
        showManagementService.updateSeatInventory(request);
        return ResponseEntity.ok(ApiResponse.success("Seat inventory updated", null));
    }
}
