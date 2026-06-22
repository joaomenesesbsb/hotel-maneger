package com.meneses.hotelmanager.domain.model.guest;


import java.util.Optional;
import java.util.UUID;

public interface GuestRepository {
    void save(Guest guest);

    Optional<Guest> findById(UUID guestId);

    public boolean guestExists(UUID guestId);

    void deleteByGuestId(UUID guestId);
}
