package com.teamtask.service.impl;

import com.teamtask.dao.UserDao;
import com.teamtask.dao.impl.UserDaoImpl;
import com.teamtask.entity.User;
import com.teamtask.entity.enums.Role;
import com.teamtask.service.UserService;

import java.util.Date;
import java.util.List;

public class UserServiceImpl implements UserService {
    private UserDao userDao;

    public UserServiceImpl(){
        userDao = new UserDaoImpl();
    }

    //注册
    @Override
    public int register(User user) {
        //用户名格式错误，返回-2
        if (user == null) {
            return -2;
        }
        if (user.getUserName() == null || user.getPassword() == null) {
            return -2;
        }
        //用户名已存在，返回-1
        if (userDao.findByName(user.getUserName()) != null) {
            return -1;
        }

        return userDao.insertUser(user);
    }

    //登录
    @Override
    public User login(String userName, String password) {
        User user = userDao.findByName(userName);
        if (user == null){
            return null;
        }
        if (!user.getPassword().equals(password)||user.getStatus() == 0) {
            return null;
        }
        return user;
    }

    //查看个人信息
    @Override
    public User findById(Integer id) {
        return userDao.findById(id);
    }

    //修改个人信息
    @Override
    public int updateUser(User user) {
        if (user == null){
            return -1;
        }
        return userDao.updateUser(user);
    }

    //显示所有用户（管理员权限）
    @Override
    public List<User> findAll() {
        return userDao.findAll();
    }

    //冻结/解封用户（管理员权限）
    @Override
    public int freezeUser(Integer id) {
        User user = userDao.findById(id);
        if (user == null) {
            return -1;
        }
        if (user.getRole() == Role.ADMIN) {
            return -2;
        }
        return userDao.updateUser(User.builder()
                .id(id)
                .status(user.getStatus() == 1 ? (short) 0 : (short) 1)
                .build());
    }

    //删除用户（管理员）
    @Override
    public int deleteUser(Integer id) {
        User user = userDao.findById(id);
        if (user == null) {
            return -1;
        }
        if (user.getRole() == Role.ADMIN) {
            return -2;
        }
        return userDao.deleteUser(id);
    }

}
