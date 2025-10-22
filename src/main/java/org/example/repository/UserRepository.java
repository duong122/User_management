package org.example.repository;

import org.example.model.User;

import java.util.List;

public interface UserRepository {

    List<User> getAllUsers();

    User addUser(User user);

    User getUserById(Integer id);

    User updateUser(User user);

    boolean deleteUser(Integer id);
}
