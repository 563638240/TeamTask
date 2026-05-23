package com.teamtask.service.impl;

import com.teamtask.dao.NoticeDao;
import com.teamtask.dao.impl.NoticeDaoImpl;
import com.teamtask.entity.Notice;
import com.teamtask.service.NoticeService;

import java.util.List;

public class NoticeServiceImpl implements NoticeService {
    private NoticeDao noticeDao;
    public NoticeServiceImpl(){
        noticeDao = new NoticeDaoImpl();
    }
    @Override
    public int addNotice(Notice notice) {
        return noticeDao.insertNotice(notice);
    }

    @Override
    public Notice findById(int id) {
        return noticeDao.findById(id);
    }

    @Override
    public int readNotice(int id) {
        if (noticeDao.findById(id) != null){
            return noticeDao.updateNotice(Notice.builder()
                    .id(id)
                    .isRead((short)1)
                    .build());
        }
        return 0;
    }

    @Override
    public List<Notice> findByUserId(int uid) {
        return noticeDao.findByUserId(uid);
    }
}
