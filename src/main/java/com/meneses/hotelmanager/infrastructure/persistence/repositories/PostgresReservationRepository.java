package com.meneses.hotelmanager.infrastructure.persistence.repositories;

import com.meneses.hotelmanager.application.exception.ReservationNotFoundException;
import com.meneses.hotelmanager.domain.model.reservation.Reservation;
import com.meneses.hotelmanager.domain.model.reservation.ReservationRepository;
import com.meneses.hotelmanager.infrastructure.persistence.SpringDataReservationRepository;
import com.meneses.hotelmanager.infrastructure.persistence.entities.ReservationEntity;
import com.meneses.hotelmanager.infrastructure.persistence.mappers.ReservationMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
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
    public Optional<Reservation> findById(UUID id) {
        return springDataRepository.findById(id).map(ReservationMapper::toDomain);
    }

    @Override
    public Reservation findReservationById(UUID id) {
        return springDataRepository.findById(id)
                .map(ReservationMapper::toDomain)
                .orElseThrow(() -> new ReservationNotFoundException(id));
    }

    @Override
    public Page<Reservation> findAllByGuestId(UUID guestId, Pageable pageable) {
        Page<ReservationEntity> entities = springDataRepository.findByGuestId(guestId, pageable);
        return entities.map(ReservationMapper::toDomain);
    }

    @Override
    public Reservation confirm(UUID id) {
        Reservation reservation = springDataRepository.findById(id)
                .map(ReservationMapper::toDomain).orElseThrow(() ->
                        new ReservationNotFoundException(id));
        reservation.confirm();
        ReservationEntity savedEntity = springDataRepository.save(ReservationMapper.toEntity(reservation));
        return ReservationMapper.toDomain(savedEntity);
    }

    @Override
    public Reservation cancel(UUID id) {
        Reservation reservation = springDataRepository.findById(id)
                .map(ReservationMapper::toDomain).orElseThrow(() ->
                        new ReservationNotFoundException(id));
        reservation.cancel();
        ReservationEntity savedEntity = springDataRepository.save(ReservationMapper.toEntity(reservation));
        return ReservationMapper.toDomain(savedEntity);
    }

    @Override
    public boolean ifReservationExists(UUID id) {
        return springDataRepository.existsById(id);
    }

    @Override
    public Reservation update(Reservation reservation) {
        ReservationEntity entityToSave = ReservationMapper.toEntity(reservation);
        ReservationEntity savedEntity = springDataRepository.save(entityToSave);

        return ReservationMapper.toDomain(savedEntity);
    }

}
