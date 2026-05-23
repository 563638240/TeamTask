package com.teamtask.controller;

import com.teamtask.entity.Notice;
import com.teamtask.entity.User;
import com.teamtask.server.SessionManager;
import com.teamtask.service.NoticeService;
import com.teamtask.service.impl.NoticeServiceImpl;

import java.util.List;

public class NoticeController {
    private NoticeService noticeService = new NoticeServiceImpl();

    /**
     * 查看我的通知
     * 格式: GET_MY_NOTICES|userId
     */
    public String getMyNotices(String[] parts) {
        if (parts.length < 2) {
            return "400|参数不足";
        }

        Integer userId = Integer.parseInt(parts[1]);
        User user = SessionManager.getCurrentUser(userId);

        if (user == null) {
            return "400|用户未登录";
        }

        List<Notice> notices = noticeService.findByUserId(userId);
        if (notices == null || notices.isEmpty()) {
            return "200|暂无通知";
        }

        StringBuilder sb = new StringBuilder("200|通知列表");
        for (Notice notice : notices) {
            sb.append("|")
                    .append(notice.getId())
                    .append(",")
                    .append(notice.getContent())
                    .append(",")
                    .append(notice.getIsRead() == 1 ? "已读" : "未读")
                    .append(",")
                    .append(notice.getCreateTime());
        }
        return sb.toString();
    }

    /**
     * 标记为已读
     * 格式: MARK_READ|userId|noticeId
     */
    public String markAsRead(String[] parts) {
        if (parts.length != 3) {
            return "400|参数不足";
        }

        Integer userId = Integer.parseInt(parts[1]);
        User user = SessionManager.getCurrentUser(userId);

        if (user == null) {
            return "400|用户未登录";
        }

        Integer noticeId = Integer.parseInt(parts[2]);
        int result = noticeService.readNotice(noticeId);

        if (result == 1) {
            return "200|已标记为已读";
        } else {
            return "500|操作失败";
        }
    }

}