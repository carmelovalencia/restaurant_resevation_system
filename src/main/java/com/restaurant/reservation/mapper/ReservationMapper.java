package com.restaurant.reservation.mapper;


import com.restaurant.reservation.dto.ReservationDto;
import com.restaurant.reservation.model.Reservation;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ReservationMapper {
    Reservation reservationDtoToReservation(ReservationDto reservationDto);

    ReservationDto reservationToReservationDto(Reservation reservation);
}
