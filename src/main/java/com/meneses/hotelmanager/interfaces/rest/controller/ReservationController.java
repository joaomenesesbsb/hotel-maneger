package com.meneses.hotelmanager.interfaces.rest.controller;

import com.meneses.hotelmanager.application.dto.request.CreateReservationRequest;
import com.meneses.hotelmanager.application.usecase.reservation.*;
import com.meneses.hotelmanager.domain.model.reservation.Reservation;
import com.meneses.hotelmanager.interfaces.rest.mappers.ReservationResponseMapper;
import com.meneses.hotelmanager.interfaces.rest.response.ReservationResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/reservations")
@RequiredArgsConstructor
public class ReservationController {

    private final CreateReservationUseCase createReservationUseCase;
    private final CancelReservationUseCase cancelReservationUseCase;
    private final ConfirmReservationUseCase confirmReservationUseCase;
    private final CheckReservationUseCase checkReservationUseCase;
    private final RescheduleReservationUseCase rescheduleReservationUseCase;

    @PostMapping
    public ResponseEntity<ReservationResponse> create(
            @RequestBody @Valid CreateReservationRequest request) {

        Reservation reservation = createReservationUseCase.execute(request);

        return ResponseEntity.ok(ReservationResponseMapper.from(reservation));
    }

}