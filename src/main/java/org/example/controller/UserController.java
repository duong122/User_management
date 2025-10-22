package org.example.controller;

import org.example.model.User;
import org.example.service.UserService;
import org.example.service.impl.UserServiceImpl;

import java.util.List;

public class UserController {

    private UserService userService = new UserServiceImpl();

     public List<User> getAllUser() {
         return userService.getAllUsers();
     }

     public User addUser(User user) {
        return userService.addUser(user);
     }

     public User getUserById(Integer id) {
         return userService.getUserById(id);
     }

    public User updateUser(User user) {
         return userService.updateUser(user);
    }

    public boolean deleteUser(Integer id) {
         return userService.deleteUser(id);
    }

}
