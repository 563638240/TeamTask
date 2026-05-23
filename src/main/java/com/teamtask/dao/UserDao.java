package com.teamtask.dao;

import com.teamtask.entity.User;

import java.util.List;

public interface UserDao {
    int insertUser(User user);
    int updateUser(User user);
    int deleteUser(Integer id);
    User findById(Integer id);
    User findByName(String userName);
    List<User> findAll();

}
