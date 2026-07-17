package com.meneses.hotelmanager.interfaces.rest.mappers;

import com.meneses.hotelmanager.domain.model.reservation.Reservation;
import com.meneses.hotelmanager.interfaces.rest.response.ReservationResponse;
import org.springframework.data.domain.Page;


public class ReservationResponseMapper {

    public static ReservationResponse from(Reservation reservation) {

        return new ReservationResponse(
                reservation.getId(),
                reservation.getPeriod().getEntry(),
                reservation.getPeriod().getDeparture(),
                reservation.getStatus(),
                reservation.getRoomType().getId(),
                reservation.getRoomType().getName(),
                reservation.getNumberOfGuests(),
                reservation.getReservedDailyRate().getAmount(),
                reservation.getGuestId(),
                reservation.getTimestamps().getRequestDate(),
                reservation.getTimestamps().getConfirmationDate()
        );
    }

    public static Page<ReservationResponse> fromList(Page<Reservation> reservations) {
        return reservations.map(ReservationResponseMapper::from);
    }

}