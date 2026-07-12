package com.meneses.hotelmanager.domain.model.reservation;


import java.util.Optional;
import java.util.UUID;

public interface ReservationRepository {
    Reservation save(Reservation reservation);

    Optional<Reservation> findById(UUID guestId);
    public Reservation findReservationById(UUID reservationId);

    Reservation confirm(UUID reservationId);

    Reservation cancel(UUID reservationId);

    boolean ifReservationExists(UUID reservationId);

    Reservation update(Reservation reservation);
}
