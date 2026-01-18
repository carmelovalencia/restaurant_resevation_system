package com.restaurant.reservation.service;

import com.restaurant.reservation.dto.Communication;
import com.restaurant.reservation.dto.ReservationDto;
import com.restaurant.reservation.dto.ReservationStatus;
import com.restaurant.reservation.mapper.ReservationMapper;
import com.restaurant.reservation.model.Reservation;
import com.restaurant.reservation.repository.ReservationRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Slf4j
@Service
public class ReservationService {
    @Autowired
    private ReservationRepository reservationRepository;

    @Autowired
    private ReservationMapper reservationMapper;

    public ReservationDto createReservation(ReservationDto reservationDto) {
        Reservation reservation = reservationMapper.reservationDtoToReservation(reservationDto);

        reservation = reservationRepository.save(reservation);

        notifyCustomer(reservation.getPreferredCommunication(), "Reservation created");

        return reservationMapper.reservationToReservationDto(reservation);
    }

    public ReservationDto cancelReservation(Long id) {
        Optional<Reservation> reservationOptional = reservationRepository.findById(id);

        if (!reservationOptional.isPresent()) {
            return null;
        }

        Reservation reservation = reservationOptional.get();
        reservation.setReservationStatus(ReservationStatus.CANCELLED);

        reservation = reservationRepository.save(reservation);

        notifyCustomer(reservation.getPreferredCommunication(), "Reservation canceled");

        return reservationMapper.reservationToReservationDto(reservation);
    }

    public List<ReservationDto> getReservations(String email) {
        List<Reservation> reservationList = reservationRepository.findByEmail(email);

        return reservationList.stream().map(reservation -> reservationMapper.reservationToReservationDto(reservation)).collect(Collectors.toList());
    }

    public ReservationDto updateReservation(Long id, LocalDateTime dateTime, Integer guestCount) {
        Optional<Reservation> reservationOptional = reservationRepository.findById(id);

        if (!reservationOptional.isPresent()) {
            return null;
        }

        Reservation reservation = reservationOptional.get();
        reservation.setDateTime(dateTime);
        reservation.setGuestsCount(guestCount);

        reservation = reservationRepository.save(reservation);

        notifyCustomer(reservation.getPreferredCommunication(), "Reservation updated");

        return reservationMapper.reservationToReservationDto(reservation);
    }

    private void notifyCustomer(Communication communication, String message) {
        if (communication == Communication.EMAIL) {
            log.info("{}. Email sent", message);
        } else {
            log.info("{}. Sms sent", message);
        }
    }

}
