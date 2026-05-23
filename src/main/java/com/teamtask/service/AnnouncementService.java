package com.teamtask.service;

import com.teamtask.entity.Announcement;

import java.util.List;

public interface AnnouncementService {
    int addAnnouncement(Announcement announcement);
    int deleteAnnouncement(int id);
    Announcement findById(int id);
    List<Announcement> findAll();
}
