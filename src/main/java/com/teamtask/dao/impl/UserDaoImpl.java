package com.teamtask.dao.impl;

import com.teamtask.dao.UserDao;
import com.teamtask.entity.User;
import com.teamtask.entity.enums.Role;
import com.teamtask.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UserDaoImpl implements UserDao {
    @Override
    public int insertUser(User user) {
        int result = 0;
        String sql = "insert into user values(null,?,?,?,?,?,?,now())";
        try(Connection c = DBUtil.getConnection();
            PreparedStatement ps = c.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)){
            ps.setString(1,user.getUserName());
            ps.setString(2,user.getPassword());
            ps.setString(3,user.getRole().getCode());
            ps.setString(4,user.getNickName());
            ps.setString(5,user.getEmail());
            ps.setShort(6,user.getStatus());
            result = ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                user.setId(rs.getInt(1));
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return result;
    }

    @Override
    public int updateUser(User user) {
        int result = 0;
        String sql = "update User set username=?,password=?,role=?,nickname=?,email=? where id=?";
        try(Connection c = DBUtil.getConnection();
            PreparedStatement ps = c.prepareStatement(sql)){
            ps.setString(1,user.getUserName());
            ps.setString(2,user.getPassword());
            ps.setString(3,user.getRole().getCode());
            ps.setString(4,user.getNickName());
            ps.setString(5,user.getEmail());
            ps.setInt(6,user.getId());
            result = ps.executeUpdate();
        }catch (SQLException e){
            e.printStackTrace();
        }
        return result;
    }

    @Override
    public int deleteUser(Integer id) {
        int result = 0;
        String sql = "delete from User where id=?";
        try(Connection c = DBUtil.getConnection();
            PreparedStatement ps = c.prepareStatement(sql)){
            ps.setInt(1,id);
            result = ps.executeUpdate();
        }catch (SQLException e){
            e.printStackTrace();
        }
        return result;
    }

    @Override
    public User findById(Integer id) {
        User user = null;
        String sql = "select * from User where id=?";
        try(Connection c = DBUtil.getConnection();
            PreparedStatement ps = c.prepareStatement(sql)){
            ps.setInt(1,id);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                user = User.builder()
                        .id(rs.getInt("id"))
                        .userName(rs.getString("username"))
                        .password(rs.getString("password"))
                        .role(Role.findByCode(rs.getString("role")))
                        .nickName(rs.getString("nickname"))
                        .email(rs.getString("email"))
                        .status(rs.getShort("status"))
                        .createTime(rs.getTimestamp("create_time"))
                        .build();
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return user;
    }

    @Override
    public User findByName(String userName) {
        User user = null;
        String sql = "select * from User where username=?";
        try(Connection c = DBUtil.getConnection();
            PreparedStatement ps = c.prepareStatement(sql)){
            ps.setString(1,userName);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                user = User.builder()
                        .id(rs.getInt("id"))
                        .userName(rs.getString("username"))
                        .password(rs.getString("password"))
                        .role(Role.findByCode(rs.getString("role")))
                        .nickName(rs.getString("nickname"))
                        .email(rs.getString("email"))
                        .status(rs.getShort("status"))
                        .createTime(rs.getTimestamp("create_time"))
                        .build();
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return user;
    }

    @Override
    public List<User> findAll() {
        List<User> list = new ArrayList<>();
        String sql = "select * from User";
        try(Connection c = DBUtil.getConnection();
            PreparedStatement ps = c.prepareStatement(sql)){
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                User user = User.builder()
                        .id(rs.getInt("id"))
                        .userName(rs.getString("username"))
                        .password(rs.getString("password"))
                        .role(Role.findByCode(rs.getString("role")))
                        .nickName(rs.getString("nickname"))
                        .email(rs.getString("email"))
                        .status(rs.getShort("status"))
                        .createTime(rs.getTimestamp("create_time"))
                        .build();
                list.add(user);
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return list;
    }
}
