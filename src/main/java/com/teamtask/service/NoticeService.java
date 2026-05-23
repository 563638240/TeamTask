package com.teamtask.service;

import com.teamtask.entity.Notice;

import java.util.List;

public interface NoticeService {
    int addNotice(Notice  notice);
    Notice findById(int id);
    int readNotice(int id);
    List<Notice> findByUserId(int uid);


}
