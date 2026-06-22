package com.meneses.hotelmanager.application.usecase.reservation;

import com.meneses.hotelmanager.application.dto.CreateReservationRequest;
import com.meneses.hotelmanager.domain.model.reservation.ReservationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@RequiredArgsConstructor
@Service
public class ConfirmReservation {

    private final ReservationRepository reservationRepository;

    public void Confirm(UUID reservationId) {
        reservationRepository.confirm(reservationId);
    }
}
