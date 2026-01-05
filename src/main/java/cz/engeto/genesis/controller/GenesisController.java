package cz.engeto.genesis.controller;

import cz.engeto.genesis.model.User;
import cz.engeto.genesis.service.GenesisService;
import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.sql.SQLException;


@RestController
public class GenesisController {
    @Autowired
    GenesisService service;
    @GetMapping("api/v1/users")
    public ResponseEntity getUsers(@RequestParam(required = false) boolean detail) throws SQLException {

        return service.getUsers(detail);
    }
    @GetMapping("api/v1/users/{ID}")
    public ResponseEntity getUser(@PathVariable int ID,@RequestParam(required = false) boolean detail) throws SQLException {
            return service.getUser(ID,detail);
    }

    @PostMapping("api/v1/users")
    public ResponseEntity createUser(@Valid @RequestBody User user) throws SQLException {
        return service.addUser(user);
    }
    @PutMapping("api/v1/users")
    public ResponseEntity updateUser(@Valid @RequestBody User user) throws SQLException {
        return service.updateUser(user);
    }

    @DeleteMapping("api/v1/users/{ID}")
    public ResponseEntity deleteUser(@PathVariable int ID) throws SQLException {
        return service.deleteUser(ID);
    }

}
