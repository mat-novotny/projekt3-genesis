package cz.engeto.genesis.model;

import jakarta.persistence.*;

import java.util.UUID;

public class UserShort {
    private int id;
    private String name;
    private String surname;
    public UserShort(User user)
    {
        id = user.getId();
        name = user.getName();
        surname = user.getSurname();

    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

}


