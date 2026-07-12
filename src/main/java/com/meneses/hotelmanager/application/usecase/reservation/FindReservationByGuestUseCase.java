package com.meneses.hotelmanager.application.usecase.reservation;

import com.meneses.hotelmanager.domain.model.reservation.Reservation;
import com.meneses.hotelmanager.domain.model.reservation.ReservationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.UUID;

@RequiredArgsConstructor
@Service
public class FindReservationByGuestUseCase {

    private final ReservationRepository reservationRepository;

    public Page<Reservation> execute(UUID id, Pageable pageable) {
        return reservationRepository.findAllByGuestId(id,pageable);
    }
}
