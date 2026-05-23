package com.teamtask.dao.impl;

import com.teamtask.dao.CommentDao;
import com.teamtask.entity.Comment;
import com.teamtask.entity.Project;
import com.teamtask.util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CommentDaoImpl implements CommentDao {
    @Override
    public int insertComment(Comment comment) {
        int result = 0;
        String sql = "insert into comment values(null,?,?,?,now())";
        try(Connection c = DBUtil.getConnection();
            PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);){
            ps.setInt(1, comment.getTaskId());
            ps.setInt(2, comment.getUserId());
            ps.setString(3, comment.getContent());
            result = ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                comment.setId(rs.getInt(1));
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return  result;
    }

    @Override
    public int deleteComment(int id) {
        int result = 0;
        String sql = "delete from comment where id = ?";
        try(Connection c = DBUtil.getConnection();
            PreparedStatement ps = c.prepareStatement(sql);){
            ps.setInt(1, id);
            result = ps.executeUpdate();
        }catch (SQLException e){
            e.printStackTrace();
        }
        return result;
    }

    @Override
    public Comment findById(int id) {
        Comment comment = null;
        String sql = "select * from comment where id = ?";
        try(Connection c = DBUtil.getConnection();
            PreparedStatement ps = c.prepareStatement(sql);){
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                comment = Comment.builder()
                        .id(rs.getInt("id"))
                        .taskId(rs.getInt("task_id"))
                        .userId(rs.getInt("user_id"))
                        .content(rs.getString("content"))
                        .createTime(rs.getTimestamp("create_time"))
                        .build();
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return comment;
    }

    @Override
    public List<Comment> findByTaskId(int taskId) {
        List<Comment> commentList = new ArrayList<>();
        String sql = "select * from comment where task_id = ?";
        try(Connection c = DBUtil.getConnection();
            PreparedStatement ps = c.prepareStatement(sql);){
            ps.setInt(1, taskId);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                Comment comment = Comment.builder()
                        .id(rs.getInt("id"))
                        .taskId(rs.getInt("task_id"))
                        .userId(rs.getInt("user_id"))
                        .content(rs.getString("content"))
                        .createTime(rs.getTimestamp("create_time"))
                        .build();
                commentList.add(comment);
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return commentList;
    }

    @Override
    public List<Comment> findByUserId(int userId) {
        List<Comment> commentList = new ArrayList<>();
        String sql = "select * from comment where user_id = ?";
        try(Connection c = DBUtil.getConnection();
            PreparedStatement ps = c.prepareStatement(sql);){
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                Comment comment = Comment.builder()
                        .id(rs.getInt("id"))
                        .taskId(rs.getInt("task_id"))
                        .userId(rs.getInt("user_id"))
                        .content(rs.getString("content"))
                        .createTime(rs.getTimestamp("create_time"))
                        .build();
                commentList.add(comment);
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return commentList;
    }

    @Override
    public List<Comment> findByUserIdAndTaskId(int userId, int taskId) {
        List<Comment> commentList = new ArrayList<>();
        String sql = "select * from comment where user_id = ? and task_id = ?";
        try(Connection c = DBUtil.getConnection();
            PreparedStatement ps = c.prepareStatement(sql);){
            ps.setInt(1, userId);
            ps.setInt(2, taskId);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                Comment comment = Comment.builder()
                        .id(rs.getInt("id"))
                        .taskId(rs.getInt("task_id"))
                        .userId(rs.getInt("user_id"))
                        .content(rs.getString("content"))
                        .createTime(rs.getTimestamp("create_time"))
                        .build();
                commentList.add(comment);
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return commentList;
    }
}
