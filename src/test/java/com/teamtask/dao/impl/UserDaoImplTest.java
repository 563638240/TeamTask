package com.teamtask.dao.impl;

import com.teamtask.dao.UserDao;
import com.teamtask.entity.User;
import com.teamtask.entity.enums.Role;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.Date;
import java.util.List;

public class UserDaoImplTest {

    private static UserDao userDao;

    @BeforeAll
    public static void init() {
       userDao = new UserDaoImpl();
    }

    @Test
    public void testInsertUser() {
        User user = User.builder()
                .userName("test")
                .password("test123")
                .role(Role.USER)
                .nickName("test")
                .email("test@123")
                .status((short) 1)
                .createTime(new Date())
                .build();
        int result = userDao.insertUser(user);
        assert result == 1;
    }

    @Test
    public void testUpdateUser() {
        User user = User.builder()
                .id(3)
                .userName("test1")
                .password("test123")
                .role(Role.USER)
                .nickName("test1")
                .email("test@123")
                .status((short) 1)
                .createTime(new Date())
                .build();
        int result = userDao.updateUser(user);
        assert result == 1;
    }

    @Test
    public void testDeleteUser() {
        int result = userDao.deleteUser(3);
        assert result == 1;
    }

    @Test
    public void testFindUserById() {
        User user = userDao.findById(1);
        System.out.println(user);
        assert user != null;
    }

    @Test
    public void testFindUserByName() {
        User user = userDao.findByName("admin");
        System.out.println(user);
        assert user != null;
    }

    @Test
    public void testFindAll() {
        List<User> users = userDao.findAll();
        System.out.println(users);
        assert users.size() > 0;
    }
}
