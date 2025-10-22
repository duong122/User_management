package org.example.repository.impl;

import com.mysql.cj.protocol.Resultset;
import org.example.config.DatabaseConfig;
import org.example.model.User;
import org.example.repository.UserRepository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserRepositoryImpl   implements UserRepository {

    private final DatabaseConfig databaseConfig = new DatabaseConfig();
    private final Connection myConnection = databaseConfig.getConnection();


    @Override
    public List<User> getAllUsers() {
        try {
            Statement statement = myConnection.createStatement();

            String mySqlQuery = "select * from users";

            ResultSet resultSet = statement.executeQuery(mySqlQuery);

            List<User> users = new ArrayList<>();

            while (resultSet.next()) {
                User user = new User();
                user.setId(resultSet.getInt("id"));
                user.setFirstName(resultSet.getString("firstName"));
                user.setLastName(resultSet.getString("lastName"));
                user.setAddress(resultSet.getString("address"));
                users.add(user);
            }
            return users;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public User addUser(User user)  {
        try {
            String sql = "INSERT INTO users ( firstName, lastName, address) VALUES (?, ?, ?)";
            PreparedStatement preparedStatement = myConnection.prepareStatement(sql);
            preparedStatement.setString(1, user.getFirstName());
            preparedStatement.setString(2, user.getLastName());
            preparedStatement.setString(3, user.getAddress());

        } catch (SQLException e) {

        }
    }

    @Override
    public User getUserById(Integer id) {
        return null;
    }

    @Override
    public User updateUser(User user) {
        return null;
    }

    @Override
    public boolean deleteUser(Integer id) {
        return false;
    }
}
