package com.teamtask.service;

import com.teamtask.entity.Comment;

import java.util.List;

public interface CommentService {
    int addComment(Comment comment);
    int deleteComment(Integer id);
    Comment findById(Integer id);
    List<Comment> findByTaskId(Integer taskId);
    List<Comment> findByUserId(Integer userId);
}
