package cz.engeto.genesis.service;

import cz.engeto.genesis.exception.GenesisException;
import cz.engeto.genesis.model.User;
import cz.engeto.genesis.model.UserLong;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import javax.xml.transform.Result;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class GenesisService {
    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection("jdbc:mysql://localhost:3306/genesis", "root", "heslo");
    }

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

    public ResponseEntity<String> addUser(UserLong user) throws SQLException {
        Connection connection = getConnection();
        ArrayList<String> IDsUsed = new ArrayList<String>();
        ResponseEntity response;
        Statement statement = connection.createStatement();

        ResultSet resultSet = statement.executeQuery("select personID from users");
        while (resultSet.next())
        {
            IDsUsed.add(resultSet.getString("personID"));
        }

        if(isIdValid(user.getPersonID()))
        {
            if(IDsUsed.contains(user.getPersonID()))
            {
                response = new ResponseEntity<>("Given personID is already in use. Given personID: " + user.getPersonID(),HttpStatus.BAD_REQUEST);
            }
            else
            {
                PreparedStatement preparedStatement = connection.prepareStatement("insert into users values (?,?,?,?)");
                preparedStatement.setString(1, user.getName());
                preparedStatement.setString(2, user.getSurname());
                preparedStatement.setString(3, user.getPersonID());
                preparedStatement.setString(4, user.getUuid().toString());
                preparedStatement.executeUpdate();
                response = new ResponseEntity<>(user.toString(),HttpStatus.OK);
            }
        }
        else
        {
            response = new ResponseEntity<>("Given personID is not a valid value. Given personID: " + user.getPersonID(),HttpStatus.BAD_REQUEST);
        }
        connection.close();
        return response;
    }

    public ResponseEntity<String> deleteUser(int id) throws SQLException{
        Connection connection = getConnection();
        ResponseEntity response;
        PreparedStatement statement = connection.prepareStatement("delete from users where id = ?");
        statement.setInt(1,id);
        int count = statement.executeUpdate();
        if(count==0)
        {
            response = new ResponseEntity<>("There are no users with the given ID. Given ID: " + id,HttpStatus.BAD_REQUEST);
        }
        else
        {
            response = new ResponseEntity<>("User with the ID " + id + " succesfully deleted.",HttpStatus.OK);
        }
        connection.close();
        return response;
    }

    public User getUser(int id) throws SQLException
    {
        Connection connection = getConnection();
        ResponseEntity response;
        PreparedStatement statement = connection.prepareStatement("select * from users where id = ?");
        statement.setInt(1,id);
        int count = statement.executeUpdate();
        ResultSet resultSet = statement.executeQuery();
        if(resultSet.next())
        {
            User user = new User(resultSet.getInt("id"),resultSet.getString("name"),resultSet.getString("surname"));
            return user;
        }
        else
        {
            throw new GenesisException("No user exists with the given ID. Given ID: " + id);
        }
    };

    public UserLong getUserLong(int id) throws SQLException
    {
        Connection connection = getConnection();
        ResponseEntity response;
        PreparedStatement statement = connection.prepareStatement("select * from users where id = ?");
        statement.setInt(1,id);
        int count = statement.executeUpdate();
        ResultSet resultSet = statement.executeQuery();
        if(resultSet.next())
        {
            UserLong user = new UserLong(resultSet.getInt("id"),resultSet.getString("name"),resultSet.getString("surname"),resultSet.getString("personID"),resultSet.getString("uuid"));
            return user;
        }
        else
        {
            throw new GenesisException("No user exists with the given ID. Given ID: " + id);
        }
    };

    public ResponseEntity<String> updateUser(User user) throws SQLException{
        Connection connection = getConnection();
        ResponseEntity response;
        PreparedStatement statement = connection.prepareStatement("update users set name = ?, surname = ? where id = ?");
        statement.setString(1,user.getName());
        statement.setString(2,user.getSurname());
        statement.setInt(3,user.getId());
        int count = statement.executeUpdate();
        if(count==0)
        {
            response = new ResponseEntity<>("There are no users with the given ID. Given ID: " + user.getId(),HttpStatus.BAD_REQUEST);
        }
        else
        {
            response = new ResponseEntity<>("User with the ID " + user.getId() + " succesfully updated.",HttpStatus.OK);
        }
        connection.close();
        return response;
    }

    public List<User> getUsers() throws SQLException {
        Connection connection = getConnection();
        Statement statement = connection.createStatement();
        ResultSet resultSet = statement.executeQuery("select * from users");
        List<User> userList = new ArrayList<User>();
        while (resultSet.next())
        {
            User user = new User(resultSet.getInt("id"),resultSet.getString("name"),resultSet.getString("surname"));
            userList.add(user);
        }
        return userList;
    }
    public List<UserLong> getUsersLong() throws SQLException {
        Connection connection = getConnection();
        Statement statement = connection.createStatement();
        ResultSet resultSet = statement.executeQuery("select * from users");
        List<UserLong> userList = new ArrayList<UserLong>();
        while (resultSet.next())
        {
            UserLong user = new UserLong(resultSet.getInt("id"),resultSet.getString("name"),resultSet.getString("surname"),resultSet.getString("personID"),resultSet.getString("uuid"));
            userList.add(user);
        }
        return userList;
    }
}
