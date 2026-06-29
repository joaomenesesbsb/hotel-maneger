package com.meneses.hotelmanager.domain.model.reservation.valueobject;

import java.time.LocalDate;

public class ReservationTimestamps {

    private final LocalDate requestDate;
    private LocalDate confirmationDate;

    public ReservationTimestamps(LocalDate requestDate, LocalDate confirmationDate) {
        this.requestDate = requestDate;
        this.confirmationDate = confirmationDate;
    }

    public static ReservationTimestamps create(){
        return new ReservationTimestamps(LocalDate.now(),null);
    }

    public LocalDate getRequestDate() {
        return requestDate;
    }

    public LocalDate getConfirmationDate() {
        return confirmationDate;
    }
    public void addConfirmationDate() {
        this.confirmationDate = LocalDate.now();
    }
}
