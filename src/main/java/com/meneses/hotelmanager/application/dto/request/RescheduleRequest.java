package com.meneses.hotelmanager.application.dto.request;

import com.meneses.hotelmanager.domain.model.reservation.valueobject.DateRange;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.antlr.v4.runtime.misc.NotNull;

import java.util.UUID;

@Getter
@NoArgsConstructor
public class RescheduleRequest {

    @NotNull
    private DateRange period;

    @NotNull
    private UUID reservationId;

    public DateRange toDateRange() {
        return new DateRange(period.getEntry(), period.getDeparture());
    }
}
