package com.restaurant.reservation.controllers;

import com.restaurant.reservation.dto.ReservationDto;
import com.restaurant.reservation.dto.ReservationStatus;
import com.restaurant.reservation.service.ReservationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequestMapping(value = "/v1/restaurant/reservation")
@RestController
public class ReservationController {

    @Autowired
    private ReservationService reservationService;

    @RequestMapping(value = "/")
    @PostMapping
    public ResponseEntity<?> createReservation(@RequestBody ReservationDto reservationDto) {
        reservationDto.setReservationStatus(ReservationStatus.BOOKED);
        return ResponseEntity.ok(reservationService.createReservation(reservationDto));
    }

    @RequestMapping(value = "/update")
    @PostMapping
    public ResponseEntity<?> updateReservation(@RequestBody ReservationDto reservationDto) {
        reservationDto = reservationService.updateReservation(reservationDto.getId(), reservationDto.getDateTime(), reservationDto.getGuestsCount());

        if (reservationDto == null) {
            return ResponseEntity.badRequest().body("Reservation does not exists");
        }

        return ResponseEntity.ok(reservationDto);
    }


    @RequestMapping(value = "/cancel/{id}")
    @PatchMapping
    public ResponseEntity<?> cancelReservation(@PathVariable Long id) {
        ReservationDto reservationDto = reservationService.cancelReservation(id);

        if (reservationDto == null) {
            return ResponseEntity.badRequest().body("Reservation does not exists");
        }

        return ResponseEntity.ok(reservationDto);
    }

    @RequestMapping(value = "/{email}")
    @GetMapping
    public ResponseEntity<?> getReservations(@PathVariable String email) {
        return ResponseEntity.ok(reservationService.getReservations(email));
    }
}
