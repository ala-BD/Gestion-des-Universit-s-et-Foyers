package com.example.demo.Services;

import com.example.demo.Entities.Reservation;
import java.util.List;

public interface ReservationService {

    Reservation addReservation(Reservation reservation);
    Reservation updateReservation(Long id, Reservation reservationDetails);
    void deleteReservation(Long id);
    Reservation getReservationById(Long id);
    List<Reservation> getAllReservations();
}
