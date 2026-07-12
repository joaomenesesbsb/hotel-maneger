package com.meneses.hotelmanager.infrastructure.persistence;

import com.meneses.hotelmanager.infrastructure.persistence.entities.ReservationEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface SpringDataReservationRepository extends JpaRepository<ReservationEntity, UUID> {

    Page<ReservationEntity> findByGuestId(UUID guestId, Pageable pageable);
}
