package com.moviebooking.repository;

import com.moviebooking.entity.ShowSeat;
import com.moviebooking.enums.SeatStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ShowSeatRepository extends JpaRepository<ShowSeat, Long> {

    List<ShowSeat> findByShowId(Long showId);

    @Query("SELECT ss FROM ShowSeat ss WHERE ss.show.id = :showId AND ss.seat.id IN :seatIds")
    List<ShowSeat> findByShowIdAndSeatIds(@Param("showId") Long showId, @Param("seatIds") List<Long> seatIds);

    long countByShowIdAndStatus(Long showId, SeatStatus status);

    @Query("SELECT MIN(ss.price) FROM ShowSeat ss WHERE ss.show.id = :showId AND ss.status = 'AVAILABLE'")
    Double findMinPriceByShowId(@Param("showId") Long showId);

    @Query("SELECT MAX(ss.price) FROM ShowSeat ss WHERE ss.show.id = :showId AND ss.status = 'AVAILABLE'")
    Double findMaxPriceByShowId(@Param("showId") Long showId);
}
