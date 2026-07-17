package com.meneses.hotelmanager.application.usecase.reservation;

import com.meneses.hotelmanager.application.dto.request.CreateReservationRequest;
import com.meneses.hotelmanager.domain.model.guest.GuestRepository;
import com.meneses.hotelmanager.domain.model.reservation.Reservation;
import com.meneses.hotelmanager.domain.model.reservation.ReservationRepository;
import com.meneses.hotelmanager.domain.model.roomtype.RoomType;
import com.meneses.hotelmanager.domain.model.roomtype.RoomTypeRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@RequiredArgsConstructor
@Service
public class CreateReservationUseCase {

    private final ReservationRepository reservationRepository;
    private final RoomTypeRepository roomTypeRepository;
    private final GuestRepository guestRepository;

    public Reservation execute(CreateReservationRequest request) {


        if (!guestRepository.guestExists(request.getGuestId())){
            throw new EntityNotFoundException("Guest not found");
        }

        RoomType roomType = roomTypeRepository.findById(request.getRoomTypeId())
                .orElseThrow(() ->
                        new IllegalArgumentException("Room type not found"));

        if (request.getNumberOfGuest() < roomType.getMaxGuests()) {
            throw new IllegalArgumentException("Number of guests must be at least 5");
        }

        if (request.getPeriod().getEntry().isBefore(LocalDate.now())) {
            throw new IllegalArgumentException(
                    "Entry date cannot be in the past"
            );
        }
        if (request.getPeriod().getDeparture().isBefore(request.getPeriod().getEntry())) {
            throw new IllegalArgumentException(
                    "Departure date cannot be before entry date"
            );
        }

        Reservation reservation = Reservation.create(
                request.getPeriod(),
                roomType,
                request.getNumberOfGuest(),
                request.getGuestId());

        return reservationRepository.save(reservation);
    }

}
