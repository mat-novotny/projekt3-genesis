package cz.engeto.genesis.service;

import cz.engeto.genesis.exception.GenesisException;
import cz.engeto.genesis.model.User;
import cz.engeto.genesis.model.UserShort;
import cz.engeto.genesis.repository.GenesisRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.sql.*;
import java.util.*;

@Service
public class GenesisService {

    @Autowired
    GenesisRepository genesisRepository;


    private boolean isIdValid(String personID)
    {
        ArrayList<String> IDsToUse = new ArrayList<String>();
        try (Scanner scanner = new Scanner(new BufferedReader(new FileReader("src/main/resources/dataPersonId.txt")))) {
            while (scanner.hasNextLine()) {
                IDsToUse.add(scanner.nextLine());
            }
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
        if(IDsToUse.contains(personID))
        {
            return true;
        }
        else
        {
            return false;
        }
    }

    public ResponseEntity addUser(User user) throws SQLException {
        List<String> IDsUsed = genesisRepository.findAllpersonIDs();
        user.setUuid(UUID.randomUUID().toString());

        if(isIdValid(user.getPersonID()))
        {
            if(IDsUsed.contains(user.getPersonID()))
            {
                return new ResponseEntity<>("Given personID is already in use. Given personID: " + user.getPersonID(),HttpStatus.BAD_REQUEST);
            }
            else
            {
                genesisRepository.save(user);
                return new ResponseEntity<>(user,HttpStatus.OK);
            }
        }
        else
        {
            return new ResponseEntity<>("Given personID is not a valid value. Given personID: " + user.getPersonID(),HttpStatus.BAD_REQUEST);
        }

    }

    public ResponseEntity deleteUser(int id) throws SQLException{
        Optional<User> user = genesisRepository.findById(id);
        if(user.isPresent())
        {
            genesisRepository.deleteById(id);
            return new ResponseEntity("User with the id " + id + "succesfully deleted.", HttpStatus.OK);
        }
        else
        {
            return new ResponseEntity("User with the given id doesn't exist. Given id: " + id, HttpStatus.BAD_REQUEST);
        }
    }

    public ResponseEntity getUser(int id, boolean detail) throws SQLException
    {
        Optional<User> user = genesisRepository.findById(id);
        if (user.isPresent())
        {
            if(detail)
            {
                return new ResponseEntity(user.get(),HttpStatus.OK);
            }
            else
            {
                return new ResponseEntity(new UserShort(user.get()),HttpStatus.OK);
            }
        }
        else
        {
           return new ResponseEntity("No user exists with the given ID. Given ID: " + id,HttpStatus.BAD_REQUEST);
        }
    };


    public ResponseEntity updateUser(User user) throws SQLException{

        Optional<User> userFull = genesisRepository.findById(user.getId());
        if(userFull.isPresent())
        {
            user.setPersonID(userFull.get().getPersonID());
            user.setUuid(userFull.get().getUuid());
            genesisRepository.save(user);
            return  new ResponseEntity(user,HttpStatus.OK);
        }
        else
        {
            return  new ResponseEntity("There are no users with the given ID. Given ID: " + user.getId(),HttpStatus.BAD_REQUEST);
        }
    }

    public ResponseEntity getUsers(boolean detail) throws SQLException {
        List<User> users = genesisRepository.findAll();
        if(detail)
        {
            return new ResponseEntity(users,HttpStatus.OK);
        }
        else
        {
            List<UserShort> usersShort = new ArrayList<UserShort>();
            for(User user:users)
            {
                usersShort.add(new UserShort(user));
            }
            return new ResponseEntity(usersShort,HttpStatus.OK);
        }
    }

}
