package com.meneses.hotelmanager.application.dto.request;

import com.meneses.hotelmanager.domain.model.reservation.valueobject.DateRange;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.antlr.v4.runtime.misc.NotNull;
import java.util.UUID;

@Getter
@NoArgsConstructor
public class CreateReservationRequest {

    @NotNull
    private DateRange period;

    private UUID roomTypeId;

    @NotNull
    private Integer numberOfGuest;

    @NotNull
    private UUID guestId;

}
