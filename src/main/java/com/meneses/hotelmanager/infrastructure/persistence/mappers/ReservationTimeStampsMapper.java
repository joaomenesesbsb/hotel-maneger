package com.meneses.hotelmanager.infrastructure.persistence.mappers;

import com.meneses.hotelmanager.infrastructure.persistence.embeddables.ReservationTimeStampsEmbeddable;
import com.meneses.hotelmanager.domain.model.reservation.valueobject.ReservationTimestamps;

public class ReservationTimeStampsMapper {

    public static ReservationTimeStampsEmbeddable toEmbeddable(
            ReservationTimestamps domain
    ) {

        if (domain == null) {
            return null;
        }

        return  new ReservationTimeStampsEmbeddable(
                domain.getRequestDate(),
                domain.getConfirmationDate()
        );
    }

    public static ReservationTimestamps toDomain(
            ReservationTimeStampsEmbeddable embeddable
    ) {

        if (embeddable == null) {
            return null;
        }

        return  new ReservationTimestamps(
                embeddable.getRequestDate(),
                embeddable.getConfirmationDate()
        );
    }
}
