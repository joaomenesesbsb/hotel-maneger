package com.meneses.hotelmanager.application.usecase.reservation;

import com.meneses.hotelmanager.domain.model.reservation.Reservation;
import com.meneses.hotelmanager.domain.model.reservation.ReservationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@RequiredArgsConstructor
@Service
public class ConfirmReservationUseCase {

    private final ReservationRepository reservationRepository;

    public Reservation execute(UUID reservationId) {
        return reservationRepository.confirm(reservationId);
    }
}
