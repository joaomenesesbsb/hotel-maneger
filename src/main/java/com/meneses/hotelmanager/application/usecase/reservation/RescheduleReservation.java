package com.meneses.hotelmanager.application.usecase.reservation;

import com.meneses.hotelmanager.application.dto.RescheduleRequest;
import com.meneses.hotelmanager.domain.model.reservation.Reservation;
import com.meneses.hotelmanager.domain.model.reservation.ReservationRepository;
import com.meneses.hotelmanager.shared.valueobject.DateRange;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class RescheduleReservation {

    private final ReservationRepository reservationRepository;

    public Reservation reschedule(RescheduleRequest newPeriod) {

        Reservation rescheduleReservation = reservationRepository.findReservationById(newPeriod.getReservationId());

        if (rescheduleReservation == null) {
            throw new EntityNotFoundException("Reservation with id " + newPeriod.getReservationId() + " not found");
        }

        DateRange newDate = new DateRange(newPeriod.getPeriod().getEntry(), newPeriod.getPeriod().getDeparture());
        rescheduleReservation.reschedule(newDate);

        return reservationRepository.update(rescheduleReservation);
    }
}
