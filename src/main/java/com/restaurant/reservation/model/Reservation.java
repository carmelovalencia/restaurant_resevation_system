package com.restaurant.reservation.model;

import com.restaurant.reservation.dto.Communication;
import com.restaurant.reservation.dto.ReservationStatus;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "reservation")
@Data
public class Reservation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String phoneNumber;
    private String email;
    private LocalDateTime dateTime;
    private Integer guestsCount;
    private Communication preferredCommunication;
    private ReservationStatus reservationStatus;
}
