package com.meneses.hotelmanager.application.usecase.reservation;

import com.meneses.hotelmanager.domain.model.guest.GuestRepository;
import com.meneses.hotelmanager.domain.model.reservation.ReservationRepository;
import com.meneses.hotelmanager.domain.model.room.RoomTypeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class CheckReservation {

    private final ReservationRepository reservationRepository;
    private final RoomTypeRepository roomTypeRepository;
    private final GuestRepository guestRepository;
}
