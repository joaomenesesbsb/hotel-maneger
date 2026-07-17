package com.meneses.hotelmanager.domain.model.reservation;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface ReservationRepository {

    Reservation save(Reservation reservation);
    Reservation findReservationById(UUID reservationId);
    Reservation confirm(UUID reservationId);
    Reservation cancel(UUID reservationId);
    boolean ifReservationExists(UUID reservationId);
    Reservation update(Reservation reservation);
    Page<Reservation> findAllByGuestId(UUID guestId, Pageable pageable);
    Page<Reservation> findAllByRoomTypeId(UUID roomTypeId, Pageable pageable);
    Page<Reservation> findAllByStatus(ReservationStatus status, Pageable pageable);
    Page<Reservation> findAllCheckingInToday(Pageable pageable);
    void delete(UUID reservationId);
}
