package org.example.userservice.service;

import org.example.userservice.model.User;

import java.util.List;

public interface UserService {

    User createUser(User user);

    User getUserById(Integer id);

    User update(Integer id, User user);

    boolean deleteUserById(Integer id);

    List<User> findUsers(User user);
}
