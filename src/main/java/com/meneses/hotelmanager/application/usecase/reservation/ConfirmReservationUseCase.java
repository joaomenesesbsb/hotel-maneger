package com.meneses.hotelmanager.application.usecase.reservation;

import com.meneses.hotelmanager.domain.model.reservation.ReservationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@RequiredArgsConstructor
@Service
public class ConfirmReservationUseCase {

    private final ReservationRepository reservationRepository;

    public void confirm(UUID reservationId) {
        reservationRepository.confirm(reservationId);
    }
}
