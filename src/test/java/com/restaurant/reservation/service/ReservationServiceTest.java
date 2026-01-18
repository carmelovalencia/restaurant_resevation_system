package com.restaurant.reservation.service;

import com.restaurant.reservation.dto.Communication;
import com.restaurant.reservation.dto.ReservationDto;
import com.restaurant.reservation.dto.ReservationStatus;
import com.restaurant.reservation.mapper.ReservationMapper;
import com.restaurant.reservation.model.Reservation;
import com.restaurant.reservation.repository.ReservationRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ReservationServiceTest {

    @Mock
    private ReservationRepository reservationRepository;

    @Mock
    private ReservationMapper reservationMapper;

    @InjectMocks
    private ReservationService reservationService;

    @Test
    void createReservation_success() {
        ReservationDto inputDto = new ReservationDto();
        Reservation reservation = new Reservation();
        reservation.setPreferredCommunication(Communication.EMAIL);

        Reservation savedReservation = new Reservation();
        savedReservation.setPreferredCommunication(Communication.EMAIL);

        ReservationDto outputDto = new ReservationDto();

        when(reservationMapper.reservationDtoToReservation(inputDto))
                .thenReturn(reservation);
        when(reservationRepository.save(reservation))
                .thenReturn(savedReservation);
        when(reservationMapper.reservationToReservationDto(savedReservation))
                .thenReturn(outputDto);

        ReservationDto result = reservationService.createReservation(inputDto);

        assertNotNull(result);
        verify(reservationRepository).save(reservation);
        verify(reservationMapper).reservationDtoToReservation(inputDto);
        verify(reservationMapper).reservationToReservationDto(savedReservation);
    }

    @Test
    void cancelReservation_success() {
        Long id = 1L;
        Reservation reservation = new Reservation();
        reservation.setReservationStatus(ReservationStatus.BOOKED);
        reservation.setPreferredCommunication(Communication.SMS);

        ReservationDto dto = new ReservationDto();

        when(reservationRepository.findById(id))
                .thenReturn(Optional.of(reservation));
        when(reservationRepository.save(reservation))
                .thenReturn(reservation);
        when(reservationMapper.reservationToReservationDto(reservation))
                .thenReturn(dto);

        ReservationDto result = reservationService.cancelReservation(id);

        assertNotNull(result);
        assertEquals(ReservationStatus.CANCELLED, reservation.getReservationStatus());
        verify(reservationRepository).save(reservation);
    }

    @Test
    void cancelReservation_notFound() {
        Long id = 99L;

        when(reservationRepository.findById(id))
                .thenReturn(Optional.empty());

        ReservationDto result = reservationService.cancelReservation(id);

        assertNull(result);
        verify(reservationRepository, never()).save(any());
    }

    @Test
    void getReservations_success() {
        String email = "test@email.com";

        Reservation reservation = new Reservation();
        ReservationDto dto = new ReservationDto();

        when(reservationRepository.findByEmail(email))
                .thenReturn(List.of(reservation));
        when(reservationMapper.reservationToReservationDto(reservation))
                .thenReturn(dto);

        List<ReservationDto> result = reservationService.getReservations(email);

        assertEquals(1, result.size());
        verify(reservationRepository).findByEmail(email);
    }

    @Test
    void updateReservation_success() {
        Long id = 1L;
        LocalDateTime newDateTime = LocalDateTime.now();
        Integer guestCount = 4;

        Reservation reservation = new Reservation();
        reservation.setPreferredCommunication(Communication.EMAIL);

        ReservationDto dto = new ReservationDto();

        when(reservationRepository.findById(id))
                .thenReturn(Optional.of(reservation));
        when(reservationRepository.save(reservation))
                .thenReturn(reservation);
        when(reservationMapper.reservationToReservationDto(reservation))
                .thenReturn(dto);

        ReservationDto result = reservationService.updateReservation(id, newDateTime, guestCount);

        assertNotNull(result);
        assertEquals(newDateTime, reservation.getDateTime());
        assertEquals(guestCount, reservation.getGuestsCount());
        verify(reservationRepository).save(reservation);
    }

    @Test
    void updateReservation_notFound() {
        Long id = 10L;

        when(reservationRepository.findById(id))
                .thenReturn(Optional.empty());

        ReservationDto result = reservationService.updateReservation(id, LocalDateTime.now(), 2);

        assertNull(result);
        verify(reservationRepository, never()).save(any());
    }
}