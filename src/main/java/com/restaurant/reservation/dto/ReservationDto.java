package com.restaurant.reservation.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ReservationDto {
    private Long id;
    private String name;
    private String phoneNumber;
    private String email;
    private LocalDateTime dateTime;
    private Integer guestsCount;
    private Communication preferredCommunication;
    private ReservationStatus reservationStatus;
}
