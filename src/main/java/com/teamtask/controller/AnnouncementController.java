package com.teamtask.controller;

import com.teamtask.entity.Announcement;
import com.teamtask.entity.User;
import com.teamtask.entity.enums.Role;
import com.teamtask.server.SessionManager;
import com.teamtask.service.AnnouncementService;
import com.teamtask.service.impl.AnnouncementImpl;

import java.util.Date;
import java.util.List;

public class AnnouncementController {
    private AnnouncementService announcementService = new AnnouncementImpl();

    /**
     * 发布公告（管理员）
     * 格式: CREATE_ANNOUNCEMENT|adminId|content
     */
    public String createAnnouncement(String[] parts) {
        if (parts.length != 3) {
            return "400|参数不足";
        }

        Integer adminId = Integer.parseInt(parts[1]);
        User admin = SessionManager.getCurrentUser(adminId);

        if (admin == null || admin.getRole() != Role.ADMIN) {
            return "403|权限不足";
        }

        String content = parts[2];

        Announcement announcement = Announcement.builder()
                .content(content)
                .updateTime(new Date())
                .build();

        int result = announcementService.addAnnouncement(announcement);
        if (result == 1) {
            return "200|公告发布成功";
        } else {
            return "500|公告发布失败";
        }
    }

    /**
     * 查看所有公告
     * 格式: GET_ALL_ANNOUNCEMENTS|userId
     */
    public String getAllAnnouncements(String[] parts) {
        if (parts.length < 2) {
            return "400|参数不足";
        }

        Integer userId = Integer.parseInt(parts[1]);
        User user = SessionManager.getCurrentUser(userId);

        if (user == null) {
            return "400|用户未登录";
        }

        List<Announcement> announcements = announcementService.findAll();
        if (announcements == null || announcements.isEmpty()) {
            return "200|暂无公告";
        }

        StringBuilder sb = new StringBuilder("200|公告列表");
        for (Announcement announcement : announcements) {
            sb.append("|")
                    .append(announcement.getId())
                    .append(",")
                    .append(announcement.getContent())
                    .append(",")
                    .append(announcement.getUpdateTime());
        }
        return sb.toString();
    }
}
