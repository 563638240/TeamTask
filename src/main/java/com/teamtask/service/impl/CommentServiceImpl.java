package com.teamtask.service.impl;

import com.teamtask.dao.CommentDao;
import com.teamtask.dao.impl.CommentDaoImpl;
import com.teamtask.entity.Comment;
import com.teamtask.service.CommentService;

import java.util.List;

public class CommentServiceImpl implements CommentService {
    private CommentDao commentDao;
    public CommentServiceImpl(){
        commentDao = new CommentDaoImpl();
    }
    @Override
    public int addComment(Comment comment) {
        return commentDao.insertComment(comment);
    }

    @Override
    public int deleteComment(Integer id) {
        return commentDao.deleteComment(id);
    }

    @Override
    public Comment findById(Integer id) {
        return commentDao.findById(id);
    }

    @Override
    public List<Comment> findByTaskId(Integer taskId) {
        return commentDao.findByTaskId(taskId);
    }

    @Override
    public List<Comment> findByUserId(Integer userId) {
        return commentDao.findByUserId(userId);
    }
}
