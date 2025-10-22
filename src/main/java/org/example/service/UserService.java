package org.example.service;

import org.example.model.User;

import java.util.List;

public interface UserService {

    List<User> getAllUsers();

    User addUser(User user);

    User getUserById(Integer id);

    User updateUser(User user);

    boolean deleteUser(Integer id);
}
