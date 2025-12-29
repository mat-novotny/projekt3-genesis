package cz.engeto.genesis.model;

import jakarta.validation.constraints.NotEmpty;

import java.util.UUID;

public class UserLong extends User{
    @NotEmpty
    private String personID;
    private UUID uuid = UUID.randomUUID();

    public UserLong(int id, String name, String surname, String personID) {
        super(id, name, surname);
        this.personID = personID;
    }

    public UserLong(int id, String name, String surname, String personID, String uuid) {
        super(id, name, surname);
        this.personID = personID;
        this.uuid = UUID.fromString(uuid);
    }

    public String getPersonID() {
        return personID;
    }

    public void setPersonID(String personID) {
        this.personID = personID;
    }

    public UUID getUuid() {
        return uuid;
    }

    public void setUuid(UUID uuid) {
        this.uuid = uuid;
    }
}


