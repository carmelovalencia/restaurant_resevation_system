package com.restaurant.reservation.repository;

import com.restaurant.reservation.model.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {
    List<Reservation> findByEmail(String email);


    @Query(nativeQuery = true, value = "SELECT * FROM reservation WHERE date_time BETWEEN DATEADD('HOUR', 4, CURRENT_TIMESTAMP) AND DATEADD('HOUR', 4, DATEADD('MINUTE', 5, CURRENT_TIMESTAMP))")
    List<Reservation> getReservationReminders();
}
