package com.meneses.hotelmanager.application.usecase.reservation;

import com.meneses.hotelmanager.application.dto.request.RescheduleRequest;
import com.meneses.hotelmanager.domain.model.reservation.Reservation;
import com.meneses.hotelmanager.domain.model.reservation.ReservationRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@RequiredArgsConstructor
@Service
@Transactional
public class RescheduleReservationUseCase {

    private final ReservationRepository reservationRepository;

    public Reservation reschedule(RescheduleRequest request) {

        Reservation reservation = reservationRepository.findReservationById(request.getReservationId());

        if (reservation == null) {
            throw new EntityNotFoundException("Reservation with id " + request.getReservationId() + " not found");
        }

        reservation.reschedule(request.toDateRange());

        return reservationRepository.update(reservation);
    }
}
