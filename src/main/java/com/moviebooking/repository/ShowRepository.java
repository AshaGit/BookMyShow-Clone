package com.moviebooking.repository;

import com.moviebooking.entity.Show;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface ShowRepository extends JpaRepository<Show, Long> {

    @Query("SELECT s FROM Show s " +
           "JOIN FETCH s.movie m " +
           "JOIN FETCH s.screen sc " +
           "JOIN FETCH sc.theatre t " +
           "JOIN FETCH t.city c " +
           "WHERE m.id = :movieId AND c.name = :cityName AND s.showDate = :date")
    List<Show> findByMovieIdAndCityAndDate(
            @Param("movieId") Long movieId,
            @Param("cityName") String cityName,
            @Param("date") LocalDate date);

    @Query("SELECT s FROM Show s " +
           "JOIN FETCH s.screen sc " +
           "WHERE sc.id = :screenId AND s.showDate = :date")
    List<Show> findByScreenIdAndShowDate(
            @Param("screenId") Long screenId,
            @Param("date") LocalDate date);

    List<Show> findByScreenTheatreIdAndShowDate(Long theatreId, LocalDate showDate);
}
