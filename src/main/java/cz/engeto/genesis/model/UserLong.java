package cz.engeto.genesis.model;

import java.util.UUID;

public class UserLong extends User{
    private String personID = "";
    private UUID uuid = UUID.randomUUID();

    public UserLong(int id, String name, String surname, String personID) {
        super(id, name, surname);
        this.personID = personID;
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


