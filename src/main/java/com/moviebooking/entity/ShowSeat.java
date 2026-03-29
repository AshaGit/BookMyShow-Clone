package com.moviebooking.entity;

import com.moviebooking.enums.SeatStatus;
import javax.persistence.*;
import lombok.*;

@Entity
@Table(name = "show_seats")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class ShowSeat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "show_id", nullable = false)
    private Show show;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "seat_id", nullable = false)
    private Seat seat;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SeatStatus status;

    private Double price;

    @Version
    private Long version; // Optimistic locking for concurrent bookings
}
