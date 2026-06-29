package com.meneses.hotelmanager.domain.model.guest;

import com.meneses.hotelmanager.domain.model.guest.valueobject.ContactInfo;
import com.meneses.hotelmanager.domain.model.guest.valueobject.PersonalInfo;

import java.util.*;

public class Guest {

    private final UUID id;
    private PersonalInfo personalInfo;
    private ContactInfo contactInfo;


    public Guest(
            UUID id,
            PersonalInfo personalInfo,
            ContactInfo contactInfo
    ) {
        this.id = id;
        this.personalInfo = personalInfo;
        this.contactInfo = contactInfo;
    }

    public static Guest create(
             PersonalInfo personalInfo,
             ContactInfo contactInfo
    ) {
        return new Guest(
                UUID.randomUUID(),
                personalInfo,
                contactInfo
        );
    }

    public static Guest restore (
            UUID id,
            PersonalInfo personalInfo,
            ContactInfo contactInfo
    ) {
        return new Guest(
                id,
                personalInfo,
                contactInfo
        );
    }

    public UUID getId() {
        return id;
    }

    public PersonalInfo getPersonalInfo() {
        return personalInfo;
    }

    public ContactInfo getContactInfo() {
        return contactInfo;
    }

}
