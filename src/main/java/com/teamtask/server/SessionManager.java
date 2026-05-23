package com.teamtask.server;

import com.teamtask.entity.User;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class SessionManager {
    private static final Map<Integer, User> sessions = new ConcurrentHashMap<>();

    private SessionManager() {}

    public static void login(Integer userId, User user) {
        sessions.put(userId, user);
    }

    public static void logout(Integer userId) {
        sessions.remove(userId);
    }

    public static User getCurrentUser(Integer userId) {
        return sessions.get(userId);
    }

    public static boolean isLoggedIn(Integer userId) {
        return sessions.containsKey(userId);
    }

    public static int getOnlineCount() {
        return sessions.size();
    }
}
