package org.example.userservice.service.impl;

import lombok.extern.slf4j.Slf4j;
import org.example.userservice.model.User;
import org.example.userservice.repository.UserRepository;
import org.example.userservice.service.UserService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Slf4j
@Transactional(readOnly = true)
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Transactional
    public User createUser(User user){
        return userRepository.save(user);
    }

    public User getUserById(Integer id){
        return userRepository.findById(id).orElse(null);
    }

    @Transactional
    public User update(Integer id, User user){
        User existuser = userRepository.findById(id).orElse(null);
        if (existuser == null){
            return null;
        }
        existuser.setName(user.getName());
        existuser.setEmail(user.getEmail());
        return userRepository.save(existuser);
    }

    @Transactional
    public boolean deleteUserById(Integer id){
        if (userRepository.existsById(id)){
            userRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public List<User> findUsers(User user){
        return userRepository.findAll();
    }

}
