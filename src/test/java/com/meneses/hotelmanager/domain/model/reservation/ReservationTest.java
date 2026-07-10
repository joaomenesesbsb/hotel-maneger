package com.meneses.hotelmanager.domain.model.reservation;

import com.meneses.hotelmanager.domain.model.room.RoomType;
import com.meneses.hotelmanager.domain.model.reservation.valueobject.DateRange;
import com.meneses.hotelmanager.shared.valueobject.Money;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

public class ReservationTest {


    private RoomType roomType;
    private Reservation reservation;
    private DateRange period;
    private UUID guestId;

    @BeforeEach
    void setup() {

        roomType = new RoomType(
                UUID.randomUUID(),
                "Luxury",
                4,
                "Luxury Room",
                Money.of(new BigDecimal("250.00"))
        );

        period = new DateRange(
                LocalDate.now(),
                LocalDate.now().plusDays(3)
        );

        guestId = UUID.randomUUID();

        reservation = Reservation.create(
                period,
                roomType,
                2,
                guestId
        );
    }

    @Test
    void shouldCreateReservationSuccessfully() {

        assertNotNull(reservation.getId());

        assertEquals(
                ReservationStatus.REQUESTED,
                reservation.getStatus()
        );

        assertEquals(
                2,
                reservation.getNumberOfGuests()
        );

        assertNotNull(
                reservation.getRequestDate()
        );
    }

    @Test
    void shouldConfirmReservation() {

        reservation.confirm();

        assertEquals(
                ReservationStatus.CONFIRMED,
                reservation.getStatus()
        );

        assertNotNull(
                reservation.getConfirmationDate()
        );
    }

    @Test
    void shouldCancelReservation() {

        reservation.cancel();

        assertEquals(
                ReservationStatus.CANCELED,
                reservation.getStatus()
        );
    }

    @Test
    void shouldRescheduleReservation() {

        DateRange newPeriod = new DateRange(
                LocalDate.now().plusDays(5),
                LocalDate.now().plusDays(8)
        );

        reservation.reschedule(newPeriod);

        assertEquals(
                newPeriod.getEntry(),
                reservation.getEntry()
        );

        assertEquals(
                newPeriod.getDeparture(),
                reservation.getDeparture()
        );
    }

    @Test
    void shouldNotRescheduleConfirmedReservation() {
        reservation.confirm();

        DateRange newPeriod = new DateRange(
                LocalDate.now().plusDays(4),
                LocalDate.now().plusDays(12)
        );
        System.out.println(newPeriod.toString());
        assertThrows(
                IllegalStateException.class,
                () -> reservation.reschedule(newPeriod)
        );
    }

    @Test
    void shouldCalculateReservationTotal() {

        Money total = reservation.getReservedDailyRate();

        assertEquals(
                Money.of(new BigDecimal("750.00")),
                total
        );
    }
}
