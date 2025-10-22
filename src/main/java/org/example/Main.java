package org.example;

import org.example.controller.UserController;
import org.example.model.User;

import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        List<User> users = new ArrayList<>();
        UserController userController = new UserController();
        users = userController.getAllUser();

        for (User user : users) {
            System.out.println(user);
        }



        System.out.println("\n\n");
        User user = new User();
        user.setId(13);
        user.setFirstName("Nguyen Van ");
        user.setLastName("A");
        user.setAddress("Ha Noi");

        System.out.println("Them user " + user.getFirstName() + " " + user.getLastName());
        users = userController.getAllUser();
        for (User user1 : users) {
            System.out.println(user1);
        }
    }
}