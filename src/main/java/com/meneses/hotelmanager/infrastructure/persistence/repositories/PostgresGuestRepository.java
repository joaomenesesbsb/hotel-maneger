package com.meneses.hotelmanager.infrastructure.persistence.repositories;

import com.meneses.hotelmanager.domain.model.guest.Guest;
import com.meneses.hotelmanager.domain.model.guest.GuestRepository;
import com.meneses.hotelmanager.infrastructure.persistence.SpringDataGuestRepository;
import com.meneses.hotelmanager.infrastructure.persistence.entities.GuestEntity;
import com.meneses.hotelmanager.infrastructure.persistence.mappers.GuestMapper;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.UUID;

@Component
public class PostgresGuestRepository implements GuestRepository {

    private final SpringDataGuestRepository springDataGuestRepository;

    public PostgresGuestRepository(SpringDataGuestRepository springDataGuestRepository) {
        this.springDataGuestRepository = springDataGuestRepository;
    }

    @Override
    public Optional<Guest> findById(UUID guestId) {
       return springDataGuestRepository.findById(guestId)
               .map(GuestMapper::toDomain);
    }

    @Override
    public void save(Guest guest) {
        springDataGuestRepository.save(GuestMapper.toEntity(guest));
    }

    public boolean guestExists(UUID guestId) {
       return springDataGuestRepository.existsById(guestId);
    }

    public void deleteByGuestId(UUID guestId) {
        springDataGuestRepository.deleteById(guestId);
    }

}
