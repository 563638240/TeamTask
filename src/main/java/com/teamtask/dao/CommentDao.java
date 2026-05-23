package com.teamtask.dao;

import com.teamtask.entity.Comment;

import java.util.List;

public interface CommentDao {
    int insertComment(Comment comment);
    int deleteComment(int id);
    Comment findById(int id);
    List<Comment> findByTaskId(int taskId);
    List<Comment> findByUserId(int userId);
    List<Comment> findByUserIdAndTaskId(int userId, int taskId);

}
