package com.teamtask.service.impl;

import com.teamtask.dao.AnnouncementDao;
import com.teamtask.dao.impl.AnnouncementDaoImpl;
import com.teamtask.entity.Announcement;
import com.teamtask.service.AnnouncementService;

import java.util.List;

public class AnnouncementImpl implements AnnouncementService {
    private AnnouncementDao announcementDao;
    public AnnouncementImpl(){
        announcementDao = new AnnouncementDaoImpl();
    }
    @Override
    public int addAnnouncement(Announcement announcement) {
        return announcementDao.insertAnnouncement(announcement);
    }

    @Override
    public int deleteAnnouncement(int id) {
        return announcementDao.deleteAnnouncement(id);
    }

    @Override
    public Announcement findById(int id) {
        return announcementDao.findById(id);
    }

    @Override
    public List<Announcement> findAll() {
        return announcementDao.findAll();
    }
}
