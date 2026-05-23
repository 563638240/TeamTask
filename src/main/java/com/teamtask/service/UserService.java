package com.teamtask.service;

import com.teamtask.entity.User;

import java.util.List;

public interface UserService {
    int register(User user);
    User login(String userName,String password);
    User findById(Integer id);
    int updateUser(User user);
    List<User> findAll();
    int freezeUser(Integer id);
    int deleteUser(Integer id);
}
