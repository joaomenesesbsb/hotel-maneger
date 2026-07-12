package com.meneses.hotelmanager.interfaces.rest.controller;

import com.meneses.hotelmanager.application.dto.request.CreateReservationRequest;
import com.meneses.hotelmanager.application.dto.request.RescheduleRequest;
import com.meneses.hotelmanager.application.usecase.reservation.*;
import com.meneses.hotelmanager.domain.model.reservation.Reservation;
import com.meneses.hotelmanager.interfaces.rest.mappers.ReservationResponseMapper;
import com.meneses.hotelmanager.interfaces.rest.response.ReservationResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/reservations")
@RequiredArgsConstructor
public class ReservationController {

    private final CreateReservationUseCase createReservationUseCase;
    private final CancelReservationUseCase cancelReservationUseCase;
    private final ConfirmReservationUseCase confirmReservationUseCase;
    private final CheckReservationUseCase checkReservationUseCase;
    private final RescheduleReservationUseCase rescheduleReservationUseCase;
    private final FindReservationByGuestUseCase findReservationByGuestUseCase;

    @PostMapping
    public ResponseEntity<ReservationResponse> create(
            @RequestBody @Valid CreateReservationRequest request) {
        Reservation reservation = createReservationUseCase.execute(request);
        return ResponseEntity.ok(ReservationResponseMapper.from(reservation));
    }
    @GetMapping
    public ResponseEntity<Page<ReservationResponse>> listByGuest(
            @RequestParam UUID guestId, Pageable pageable) {
        Page<Reservation> reservations = findReservationByGuestUseCase.execute(guestId, pageable);
        return ResponseEntity.ok(ReservationResponseMapper.fromList(reservations));
    }

    @PutMapping(value = "/{id}/cancel")
    public ResponseEntity<ReservationResponse> cancel(@PathVariable UUID id) {
        Reservation reservation = cancelReservationUseCase.execute(id);
        return ResponseEntity.ok(ReservationResponseMapper.from(reservation));
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<ReservationResponse> check(@PathVariable UUID id) {
        Reservation reservation = checkReservationUseCase.execute(id);
        return ResponseEntity.ok(ReservationResponseMapper.from(reservation));
    }

    @PatchMapping(value = "/{id}/confirm")
    public ResponseEntity<ReservationResponse> confirm(@PathVariable UUID id) {
        Reservation reservation = confirmReservationUseCase.execute(id);
        return ResponseEntity.ok(ReservationResponseMapper.from(reservation));
    }

    @PutMapping(value = "/{id}/reschedule")
    public ResponseEntity<ReservationResponse> reschedule(
            @RequestBody @Valid RescheduleRequest request) {
        Reservation reservation = rescheduleReservationUseCase.execute(request);
        return ResponseEntity.ok(ReservationResponseMapper.from(reservation));
    }

}