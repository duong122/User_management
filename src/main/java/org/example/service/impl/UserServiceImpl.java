package org.example.service.impl;

import org.example.model.User;
import org.example.repository.UserRepository;
import org.example.repository.impl.UserRepositoryImpl;
import org.example.service.UserService;

import java.security.InvalidParameterException;
import java.util.List;

public class UserServiceImpl implements UserService {

    private UserRepository userRepository = new UserRepositoryImpl();

    @Override
    public List<User> getAllUsers() {
        return userRepository.getAllUsers();
    }

    @Override
    public User addUser(User user)  {
        if (user == null || getUserById(user.getId()) == null
            || user.getFirstName() == null || user.getLastName() == null || user.getAddress() == null) {
            throw new InvalidParameterException("Lỗi thông tin user nhận vào ");
        }
        return userRepository.addUser(user);
    }

    @Override
    public User getUserById(Integer id) {
        if(id == null || id < 0) {
            throw new InvalidParameterException("Id không hợp lệ");
        }
        return userRepository.getUserById(id);
    }

    @Override
    public User updateUser(User user) {
        if (user == null || getUserById(user.getId()) == null
                || user.getFirstName() == null || user.getLastName() == null || user.getAddress() == null) {
            throw new InvalidParameterException("Lỗi thông tin user nhận vào ");
        }
        return userRepository.updateUser(user);
    }

    @Override
    public boolean deleteUser(Integer id) {
        if (id == null || id < 0 || getUserById(id) == null) {
            throw new InvalidParameterException("Lỗi thông tin user id nhận vào ");
        }
        return userRepository.deleteUser(id);
    }
}
