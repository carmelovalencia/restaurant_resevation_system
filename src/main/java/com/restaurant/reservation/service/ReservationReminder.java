package com.restaurant.reservation.service;

import com.restaurant.reservation.dto.Communication;
import com.restaurant.reservation.model.Reservation;
import com.restaurant.reservation.repository.ReservationRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;

@Slf4j
@Component
public class ReservationReminder {
    @Autowired
    private ReservationRepository reservationRepository;

    //every 5 minutes
    @Scheduled(fixedRate = 300000)
    public void sendReminders() {
        log.info("Fetching reservation reminders..");

        List<Reservation> reservationList = reservationRepository.getReservationReminders();

        log.info("Found {} reservation reminders.", reservationList.size());

        reservationList.forEach(reservation -> {
            if (reservation.getPreferredCommunication() == Communication.EMAIL) {
                log.info("Email Sent. Reminder on your reservation this {} for {} guests. ", reservation.getDateTime(), reservation.getGuestsCount());
            } else {
                log.info("Sms Sent. Reminder on your reservation this {} for {} guests.", reservation.getDateTime(), reservation.getGuestsCount());
            }
        });
    }
}
