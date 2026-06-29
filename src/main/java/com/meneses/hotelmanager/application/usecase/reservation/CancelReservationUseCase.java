package com.meneses.hotelmanager.application.usecase.reservation;

import com.meneses.hotelmanager.domain.model.reservation.ReservationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@RequiredArgsConstructor
@Service
public class CancelReservationUseCase {

    private final ReservationRepository reservationRepository;

    public void cancel(UUID reservationId) {
        reservationRepository.cancel(reservationId);
    }
}
