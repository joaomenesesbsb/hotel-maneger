package com.meneses.hotelmanager.infrastructure.persistence.repositories;

import com.meneses.hotelmanager.domain.model.reservation.Reservation;
import com.meneses.hotelmanager.domain.model.reservation.ReservationRepository;
import com.meneses.hotelmanager.infrastructure.persistence.SpringDataReservationRepository;
import com.meneses.hotelmanager.infrastructure.persistence.entities.ReservationEntity;
import com.meneses.hotelmanager.infrastructure.persistence.mappers.ReservationMapper;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.UUID;

@Component
public class PostgresReservationRepository implements ReservationRepository {

    private final SpringDataReservationRepository springDataRepository;

    public PostgresReservationRepository(SpringDataReservationRepository springDataRepository) {
        this.springDataRepository = springDataRepository;
    }

    @Override
    public Reservation save(Reservation reservation) {
        ReservationEntity entityToSave = ReservationMapper.toEntity(reservation);
        ReservationEntity savedEntity = springDataRepository.save(entityToSave);
        return ReservationMapper.toDomain(savedEntity);
    }

    @Override
    public Optional<Reservation> findById(UUID reservationId) {
        return springDataRepository.findById(reservationId).map(ReservationMapper::toDomain);
    }

    @Override
    public Reservation findReservationById(UUID reservationId) {
        return springDataRepository.findById(reservationId)
                .map(ReservationMapper::toDomain)
                .orElseThrow(() -> new RuntimeException("Reservation not found"));
    }


    @Override
    public void confirm(UUID reservationId) {
        Reservation reservation = springDataRepository.findById(reservationId)
                .map(ReservationMapper::toDomain).orElseThrow(() ->
                        new EntityNotFoundException("Reservation not found"));
        reservation.confirm();
        springDataRepository.save(ReservationMapper.toEntity(reservation));
    }

    @Override
    public Reservation cancel(UUID reservationId) {
        Reservation reservation = springDataRepository.findById(reservationId)
                .map(ReservationMapper::toDomain).orElseThrow(() ->
                        new EntityNotFoundException("Reservation not found"));
        reservation.cancel();
        ReservationEntity cancelledEntity = springDataRepository.save(ReservationMapper.toEntity(reservation));
        return ReservationMapper.toDomain(cancelledEntity);
    }

    @Override
    public boolean ifReservationExists(UUID reservationId) {
        return springDataRepository.existsById(reservationId);
    }

    @Override
    public Reservation update(Reservation reservation) {
        ReservationEntity entityToSave = ReservationMapper.toEntity(reservation);
        ReservationEntity savedEntity = springDataRepository.save(entityToSave);

        return ReservationMapper.toDomain(savedEntity);
    }

}
