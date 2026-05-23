package com.teamtask.dao;

import com.teamtask.entity.Notice;

import java.util.List;

public interface NoticeDao {
    int insertNotice(Notice notice);
    int updateNotice(Notice notice);
    int deleteNotice(int id);
    Notice findById(int id);
    List<Notice> findByUserId(int userId);
    List<Notice> findAll();
}
