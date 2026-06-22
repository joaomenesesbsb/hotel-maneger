package com.meneses.hotelmanager.application.dto;

import com.meneses.hotelmanager.shared.valueobject.DateRange;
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
