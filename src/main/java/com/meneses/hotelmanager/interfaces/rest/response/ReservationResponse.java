package com.meneses.hotelmanager.interfaces.rest.response;

import com.meneses.hotelmanager.domain.model.reservation.ReservationStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class ReservationResponse {

    private UUID id;
    private LocalDate entryDate;
    private LocalDate departureDate;
    private ReservationStatus status;
    private UUID roomTypeId;
    private String roomTypeName;
    private Integer numberOfGuests;
    private BigDecimal reservedDailyRate;
    private UUID guestId;
    private LocalDate createdAt;
    private LocalDate updatedAt;

}
