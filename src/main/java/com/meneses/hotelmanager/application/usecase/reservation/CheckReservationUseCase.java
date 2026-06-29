package com.meneses.hotelmanager.application.usecase.reservation;

import com.meneses.hotelmanager.domain.model.reservation.Reservation;
import com.meneses.hotelmanager.domain.model.reservation.ReservationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@RequiredArgsConstructor
@Service
public class CheckReservationUseCase {

    private final ReservationRepository reservationRepository;

    public Optional<Reservation> CheckByReservationId(UUID reservationId) {
        return reservationRepository.findById(reservationId);
    }

}
