package com.teamtask.controller;

import com.teamtask.entity.User;
import com.teamtask.entity.enums.Role;
import com.teamtask.server.SessionManager;
import com.teamtask.service.UserService;
import com.teamtask.service.impl.UserServiceImpl;

import java.util.Date;
import java.util.List;

public class UserController {
    private UserService userService = new UserServiceImpl();

    /**
     * 注册
     * 格式: REGISTER|username|password|role|nickname|email
     */
    public String register(String[] parts) {
        if (parts.length != 6) {
            return "400|参数不足";
        }

        String username = parts[1];
        String password = parts[2];
        String nickname = parts[4];
        String email = parts[5];

        User user = User.builder()
                .userName(username)
                .password(password)
                .role(Role.USER)
                .nickName(nickname)
                .email(email)
                .status((short) 1)
                .createTime(new Date())
                .build();

        int result = userService.register(user);
        if (result == 1) {
            return "200|注册成功|"+user.getId();
        } else if (result == -1) {
            return "400|用户名已存在";
        } else {
            return "500|注册失败";
        }
    }

    /**
     * 登录
     * 格式: LOGIN|username|password
     */
    public String login(String[] parts) {
        if (parts.length < 3) {
            return "400|参数不足";
        }
        String username = parts[1];
        String password = parts[2];

        User user = userService.login(username, password);
        if (user == null) {
            return "400|用户名或密码错误";
        }else {
            SessionManager.login(user.getId(), user);
            System.out.println("[在线用户] " + SessionManager.getOnlineCount());
            return "200|登录成功|" + user.getId() + "|" + user.getUserName() + "|" + user.getRole().getCode();
        }
    }

    /**
     * 退出登录
     * 格式：LOGOUT|userId
     */
    public String logout(String[] parts){
        if (parts.length < 2) {
            return "400|参数不足";
        }
        Integer userId = Integer.parseInt(parts[1]);

        if (!SessionManager.isLoggedIn(userId)) {
            return "400|用户未登录";
        }

        SessionManager.logout(userId);
        System.out.println("[在线用户] " + SessionManager.getOnlineCount());
        return "200|退出成功";
    }

    /**
     * 获取用户个人信息
     * 格式：GET_USER_INFO|userId
     */
    public String getUserInfo(String[] parts) {
        if (parts.length < 2) {
            return "400|参数不足";
        }
        Integer userId = Integer.parseInt(parts[1]);
        User user = SessionManager.getCurrentUser(userId);

        if (user == null) {
            return "400|用户未登录或不存在";
        } else {
            return "200|获取用户信息成功|" + user.getId() + "|" + user.getUserName() + "|" + user.getNickName() + "|" + user.getEmail() + "|" + user.getRole().getCode();
        }
    }

    /**
     * 修改用户个人信息
     * 格式：UPDATE_USER_INFO|userId|username|password|nickname|email
     */
    public String updateUserInfo(String[] parts){
        if (parts.length != 6) {
            return "400|参数不足";
        }

        Integer userId = Integer.parseInt(parts[1]);
        User currentUser = SessionManager.getCurrentUser(userId);

        if (currentUser == null) {
            return "400|用户未登录";
        }

        User user = User.builder()
                .id(userId)
                .userName(parts[2])
                .password(parts[3])
                .nickName(parts[4])
                .email(parts[5])
                .role(currentUser.getRole())
                .status(currentUser.getStatus())
                .createTime(currentUser.getCreateTime())
                .build();

        int result = userService.updateUser(user);
        if (result == 1) {
            SessionManager.login(userId, user);
            return "200|修改成功";
        } else {
            return "500|修改失败";
        }
    }

    /**
     * 显示所有用户（管理员）
     * 格式：SHOW_ALL_USERS|adminId
     */
    public String showAllUsers(String[] parts){
        if (parts.length < 2) {
            return "400|参数不足";
        }

        Integer adminId = Integer.parseInt(parts[1]);
        User admin = SessionManager.getCurrentUser(adminId);

        if (admin == null || admin.getRole() != Role.ADMIN) {
            return "403|权限不足";
        }

        List<User> users = userService.findAll();
        if (users == null || users.isEmpty()) {
            return "200|暂无用户数据";
        }

        StringBuilder sb = new StringBuilder("200|用户列表");
        for (User user : users) {
            sb.append("|")
                    .append(user.getId())
                    .append(",")
                    .append(user.getUserName())
                    .append(",")
                    .append(user.getNickName())
                    .append(",")
                    .append(user.getRole().getCode())
                    .append(",")
                    .append(user.getStatus() == 1 ? "正常" : "冻结");
        }
        return sb.toString();
    }

    /**
     * 冻结或解冻用户（管理员）
     * 格式：FREEZE_USER|adminId|targetUserId
     */
    public String freezeUser(String[] parts){
        if (parts.length != 3){
            return "400|参数不足";
        }

        Integer adminId = Integer.parseInt(parts[1]);
        User admin = SessionManager.getCurrentUser(adminId);

        if (admin == null || admin.getRole() != Role.ADMIN) {
            return "403|权限不足";
        }

        Integer targetUserId = Integer.parseInt(parts[2]);
        User targetUser = userService.findById(targetUserId);

        if (targetUser == null){
            return "400|用户不存在";
        }

        if (targetUser.getRole() == Role.ADMIN) {
            return "403|不能操作管理员账户";
        }

        int result = userService.freezeUser(targetUserId);
        if (result == 1) {
            String action = targetUser.getStatus() == 1 ? "冻结" : "解冻";
            return "200|" + action + "成功";
        } else if (result == -1) {
            return "400|操作失败";
        } else if (result == -2) {
            return "403|不能冻结管理员账户";
        } else {
            return "500|未知错误";
        }
    }

    /**
     * 删除用户（管理员）
     * 格式：DELETE_USER|adminId|targetUserId
     */
    public String deleteUser(String[] parts){
        if (parts.length != 3){
            return "400|参数不足";
        }

        Integer adminId = Integer.parseInt(parts[1]);
        User admin = SessionManager.getCurrentUser(adminId);

        if (admin == null || admin.getRole() != Role.ADMIN) {
            return "403|权限不足";
        }

        Integer targetUserId = Integer.parseInt(parts[2]);
        User targetUser = userService.findById(targetUserId);

        if (targetUser == null) {
            return "400|用户不存在";
        }

        if (targetUser.getRole() == Role.ADMIN) {
            return "403|不能删除管理员账户";
        }

        int result = userService.deleteUser(targetUserId);
        if (result == 1) {
            return "200|删除成功";
        } else {
            return "500|删除失败";
        }
    }

}
