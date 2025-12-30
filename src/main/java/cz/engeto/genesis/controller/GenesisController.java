package cz.engeto.genesis.controller;

import cz.engeto.genesis.model.User;
import cz.engeto.genesis.service.GenesisService;
import jakarta.validation.Valid;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tools.jackson.databind.util.JSONPObject;

import java.sql.SQLException;
import java.util.List;

@RestController
public class GenesisController {
    @Autowired
    GenesisService service;
    @GetMapping("v1/users")
    public ResponseEntity<List<JSONObject>> getUsers(@RequestParam(required = false) boolean detail) throws SQLException {

        var response =  service.getUsers(detail);
        return response;
    }
    @GetMapping("v1/users/{ID}")
    public ResponseEntity<JSONObject> getUser(@PathVariable int ID,@RequestParam(required = false) boolean detail) throws SQLException {
            return service.getUser(ID,detail);
    }

    @PostMapping("v1/users")
    public ResponseEntity<JSONObject> createUser(@Valid @RequestBody User user) throws SQLException {
        return service.addUser(user);
    }
    @PutMapping("v1/users")
    public ResponseEntity<JSONObject> updateUser(@Valid @RequestBody User user) throws SQLException {
        return service.updateUser(user);
    }

    @DeleteMapping("v1/users/{ID}")
    public ResponseEntity<String> deleteUser(@PathVariable int ID) throws SQLException {
        service.deleteUser(ID);
        return new ResponseEntity<>("User with the ID " + ID + " deleted.", HttpStatus.OK);
    }

}
