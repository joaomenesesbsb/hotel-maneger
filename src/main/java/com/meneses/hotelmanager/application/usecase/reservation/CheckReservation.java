package com.meneses.hotelmanager.application.usecase.reservation;

import com.meneses.hotelmanager.domain.model.guest.GuestRepository;
import com.meneses.hotelmanager.domain.model.reservation.Reservation;
import com.meneses.hotelmanager.domain.model.reservation.ReservationRepository;
import com.meneses.hotelmanager.domain.model.room.RoomTypeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@RequiredArgsConstructor
@Service
public class CheckReservation {

    private final ReservationRepository reservationRepository;
    private final GuestRepository guestRepository;

    public Optional<Reservation> CheckByResservationId(UUID resservationId) {
        return reservationRepository.findById(resservationId);
    }

}
