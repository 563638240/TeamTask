package com.teamtask.client;

import com.teamtask.entity.enums.Role;

import java.io.*;
import java.net.Socket;
import java.util.Scanner;

public class clientMain {
    private static final String SERVER_HOST = "localhost";
    private static final int SERVER_PORT = 8888;

    private Socket socket;
    private BufferedReader reader;
    private PrintWriter writer;
    private Scanner scanner;

    private Integer currentUserId;
    private String currentUsername;
    private Role currentRole;

    public static void main(String[] args) {
        clientMain client = new clientMain();
        client.start();
    }

    public void start() {
        try {
            connectToServer();
            showLoginMenu();
        } catch (Exception e) {
            System.err.println("客户端启动失败: " + e.getMessage());
            e.printStackTrace();
        } finally {
            close();
        }
    }

    private void connectToServer() throws IOException {
        socket = new Socket(SERVER_HOST, SERVER_PORT);
        reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        writer = new PrintWriter(socket.getOutputStream(), true);
        scanner = new Scanner(System.in);
        System.out.println("========== 连接到服务器成功 ==========");
    }

    private void showLoginMenu() {
        while (true) {
            System.out.println("\n========== TeamTask 登录系统 ==========");
            System.out.println("1. 注册");
            System.out.println("2. 登录");
            System.out.println("0. 退出");
            System.out.print("请选择操作: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    handleRegister();
                    break;
                case "2":
                    handleLogin();
                    break;
                case "0":
                    System.out.println("感谢使用，再见！");
                    return;
                default:
                    System.out.println("无效选择，请重新输入");
            }
        }
    }

    private void handleRegister() {
        System.out.println("\n========== 用户注册 ==========");
        System.out.print("用户名: ");
        String username = scanner.nextLine().trim();

        System.out.print("密码: ");
        String password = scanner.nextLine().trim();

        System.out.print("昵称: ");
        String nickname = scanner.nextLine().trim();

        System.out.print("邮箱: ");
        String email = scanner.nextLine().trim();

        String request = "register|" + username + "|" + password + "|user|" + nickname + "|" + email;
        String response = sendRequest(request);
        handleResponse(response, "注册");
    }

    private void handleLogin() {
        System.out.println("\n========== 用户登录 ==========");
        System.out.print("用户名: ");
        String username = scanner.nextLine().trim();

        System.out.print("密码: ");
        String password = scanner.nextLine().trim();

        String request = "login|" + username + "|" + password;
        String response = sendRequest(request);

        if (response.startsWith("200")) {
            String[] parts = response.split("\\|");
            currentUserId = Integer.parseInt(parts[2]);
            currentUsername = parts[3];
            currentRole = Role.findByCode(parts[4]);

            System.out.println("登录成功！欢迎, " + currentUsername);
            System.out.println("用户ID: " + currentUserId);
            System.out.println("角色: " + (currentRole == Role.ADMIN ? "管理员" : "普通用户"));

            showMainMenu();
        } else {
            System.out.println("登录失败: " + response.substring(4));
        }
    }

    private void showMainMenu() {
        while (true) {
            System.out.println("\n========== TeamTask 主菜单 ==========");
            System.out.println("1. 项目管理");
            System.out.println("2. 任务管理");
            System.out.println("3. 查看公告");
            System.out.println("4. 查看通知");
            System.out.println("5. 个人信息");
            if (currentRole == Role.ADMIN) {
                System.out.println("6. 用户管理");
                System.out.println("7. 发布公告");
            }
            System.out.println("0. 退出登录");
            System.out.print("请选择: ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    handleProjectMenu();
                    break;
                case "2":
                    handleTaskMenu();
                    break;
                case "3":
                    handleAnnouncements();
                    break;
                case "4":
                    handleNotices();
                    break;
                case "5":
                    handleProfile();
                    break;
                case "6":
                    if (currentRole == Role.ADMIN) {
                        handleUserManagement();
                    }
                    break;
                case "7":
                    if (currentRole == Role.ADMIN) {
                        handleCreateAnnouncement();
                    }
                    break;
                case "0":
                    sendRequest("logout|" + currentUserId);
                    currentUserId = null;
                    currentUsername = null;
                    currentRole = null;
                    return;
                default:
                    System.out.println("无效选择，请重新输入");
            }
        }
    }

    // ==================== 项目管理 ====================
    private void handleProjectMenu() {
        while (true) {
            System.out.println("\n========== 项目管理 ==========");
            System.out.println("1. 查看所有项目");
            System.out.println("2. 创建新项目");
            System.out.println("3. 查看项目详情及任务");
            System.out.println("0. 返回上级菜单");
            System.out.print("请选择: ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    viewAllProjects();
                    break;
                case "2":
                    createNewProject();
                    break;
                case "3":
                    viewProjectWithTasks();
                    break;
                case "0":
                    return;
                default:
                    System.out.println("无效选择，请重新输入");
            }
        }
    }

    private void viewAllProjects() {
        String response = sendRequest("get_all_projects|" + currentUserId);
        if (response.startsWith("200")) {
            String message = response.substring(4);
            if ("暂无项目".equals(message)) {
                System.out.println(message);
            } else {
                String[] projects = message.split("\\|");
                System.out.println("\n项目列表:");
                for (int i = 1; i < projects.length; i++) {
                    String[] fields = projects[i].split(",");
                    System.out.println("  [" + fields[0] + "] " + fields[1] + " - " + fields[2]);
                    System.out.println("      创建者ID: " + fields[3] + ", 创建时间: " + fields[4]);
                }
            }
        } else {
            System.out.println("获取项目列表失败: " + response.substring(4));
        }
    }

    private void createNewProject() {
        System.out.println("\n========== 创建新项目 ==========");
        System.out.print("项目名称: ");
        String name = scanner.nextLine().trim();

        System.out.print("项目描述: ");
        String description = scanner.nextLine().trim();

        String request = "create_project|" + currentUserId + "|" + name + "|" + description;
        String response = sendRequest(request);
        handleResponse(response, "创建项目");
    }

    private void viewProjectWithTasks() {
        System.out.print("请输入项目ID: ");
        String projectId = scanner.nextLine().trim();

        String detailResponse = sendRequest("get_project_detail|" + currentUserId + "|" + projectId);
        if (detailResponse.startsWith("200")) {
            System.out.println("\n========== 项目详情 ==========");
            System.out.println(detailResponse.substring(4));
        } else {
            System.out.println("获取项目详情失败: " + detailResponse.substring(4));
            return;
        }

        String tasksResponse = sendRequest("get_project_tasks|" + currentUserId + "|" + projectId);
        if (tasksResponse.startsWith("200")) {
            String message = tasksResponse.substring(4);
            if ("该项目暂无任务".equals(message)) {
                System.out.println("\n该项目暂无任务");
            } else {
                displayTasks(message);
            }
        }

        System.out.println("\n========== 任务操作 ==========");
        System.out.println("1. 创建任务");
        System.out.println("2. 领取任务");
        System.out.println("3. 更新任务状态");
        System.out.println("4. 删除任务");
        System.out.println("5. 查看任务评论");
        System.out.println("6. 添加评论");
        System.out.println("0. 返回");
        System.out.print("请选择: ");

        String taskChoice = scanner.nextLine().trim();
        handleTaskOperation(projectId, taskChoice);
    }

    private void handleTaskOperation(String projectId, String choice) {
        switch (choice) {
            case "1":
                createNewTask(projectId);
                break;
            case "2":
                assignTask();
                break;
            case "3":
                updateTaskStatus();
                break;
            case "4":
                deleteTask();
                break;
            case "5":
                viewComments();
                break;
            case "6":
                addComment();
                break;
            case "0":
                break;
            default:
                System.out.println("无效选择");
        }
    }

    private void createNewTask(String projectId) {
        System.out.println("\n========== 创建任务 ==========");
        System.out.print("任务标题: ");
        String title = scanner.nextLine().trim();

        System.out.print("任务内容: ");
        String content = scanner.nextLine().trim();

        System.out.print("优先级 (low/medium/high): ");
        String priority = scanner.nextLine().trim();

        System.out.print("截止日期 (yyyy-MM-dd): ");
        String deadline = scanner.nextLine().trim();

        System.out.print("分配给 (用户ID, 0表示不分配): ");
        String assignedTo = scanner.nextLine().trim();

        String request = "create_task|" + currentUserId + "|" + title + "|" + content + "|" +
                projectId + "|" + priority + "|" + deadline + "|" + assignedTo;
        String response = sendRequest(request);
        handleResponse(response, "创建任务");
    }

    private void assignTask() {
        System.out.print("请输入任务ID: ");
        String taskId = scanner.nextLine().trim();

        String request = "assign_task|" + currentUserId + "|" + taskId;
        String response = sendRequest(request);
        handleResponse(response, "领取任务");
    }

    private void updateTaskStatus() {
        System.out.print("请输入任务ID: ");
        String taskId = scanner.nextLine().trim();

        System.out.print("新状态 (todo/doing/done): ");
        String status = scanner.nextLine().trim();

        String request = "update_task_status|" + currentUserId + "|" + taskId + "|" + status;
        String response = sendRequest(request);
        handleResponse(response, "更新状态");
    }

    private void deleteTask() {
        System.out.print("请输入任务ID: ");
        String taskId = scanner.nextLine().trim();

        String request = "delete_task|" + currentUserId + "|" + taskId;
        String response = sendRequest(request);
        handleResponse(response, "删除任务");
    }

    private void viewComments() {
        System.out.print("请输入任务ID: ");
        String taskId = scanner.nextLine().trim();

        String response = sendRequest("get_comments|" + currentUserId + "|" + taskId);
        if (response.startsWith("200")) {
            String message = response.substring(4);
            if ("暂无评论".equals(message)) {
                System.out.println(message);
            } else {
                String[] comments = message.split("\\|");
                System.out.println("\n评论列表:");
                for (int i = 1; i < comments.length; i++) {
                    String[] fields = comments[i].split(",");
                    System.out.println("  [" + fields[0] + "] 用户" + fields[1] + ": " + fields[2]);
                    System.out.println("      时间: " + fields[3]);
                }
            }
        } else {
            System.out.println("获取评论失败: " + response.substring(4));
        }
    }

    private void addComment() {
        System.out.print("请输入任务ID: ");
        String taskId = scanner.nextLine().trim();

        System.out.print("评论内容: ");
        String content = scanner.nextLine().trim();

        String request = "add_comment|" + currentUserId + "|" + taskId + "|" + content;
        String response = sendRequest(request);
        handleResponse(response, "添加评论");
    }

    // ==================== 任务管理 ====================
    private void handleTaskMenu() {
        while (true) {
            System.out.println("\n========== 任务管理 ==========");
            System.out.println("1. 查看我的任务");
            System.out.println("0. 返回上级菜单");
            System.out.print("请选择: ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    viewMyTasks();
                    break;
                case "0":
                    return;
                default:
                    System.out.println("无效选择，请重新输入");
            }
        }
    }

    private void viewMyTasks() {
        String response = sendRequest("get_my_tasks|" + currentUserId);
        if (response.startsWith("200")) {
            String message = response.substring(4);
            if (message.contains("还没有承接任何任务")) {
                System.out.println(message);
            } else {
                displayTasks(message);
            }
        } else {
            System.out.println("获取任务列表失败: " + response.substring(4));
        }
    }

    // ==================== 公告管理 ====================
    private void handleAnnouncements() {
        String response = sendRequest("get_all_announcements|" + currentUserId);
        if (response.startsWith("200")) {
            String message = response.substring(4);
            if ("暂无公告".equals(message)) {
                System.out.println(message);
            } else {
                String[] announcements = message.split("\\|");
                System.out.println("\n========== 系统公告 ==========");
                for (int i = 1; i < announcements.length; i++) {
                    String[] fields = announcements[i].split(",");
                    System.out.println("[" + fields[0] + "] " + fields[1]);
                    System.out.println("    发布时间: " + fields[2]);
                }
            }
        } else {
            System.out.println("获取公告失败: " + response.substring(4));
        }
    }

    private void handleCreateAnnouncement() {
        System.out.print("请输入公告内容: ");
        String content = scanner.nextLine().trim();

        String request = "create_announcement|" + currentUserId + "|" + content;
        String response = sendRequest(request);
        handleResponse(response, "发布公告");
    }

    // ==================== 通知管理 ====================
    private void handleNotices() {
        while (true) {
            System.out.println("\n========== 我的通知 ==========");
            System.out.println("1. 查看所有通知");
            System.out.println("2. 标记为已读");
            System.out.println("0. 返回上级菜单");
            System.out.print("请选择: ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    viewMyNotices();
                    break;
                case "2":
                    markNoticeAsRead();
                    break;
                case "0":
                    return;
                default:
                    System.out.println("无效选择，请重新输入");
            }
        }
    }

    private void viewMyNotices() {
        String response = sendRequest("get_my_notices|" + currentUserId);
        if (response.startsWith("200")) {
            String message = response.substring(4);
            if ("暂无通知".equals(message)) {
                System.out.println(message);
            } else {
                String[] notices = message.split("\\|");
                System.out.println("\n通知列表:");
                for (int i = 1; i < notices.length; i++) {
                    String[] fields = notices[i].split(",");
                    System.out.println("[" + fields[0] + "] " + fields[1]);
                    System.out.println("    状态: " + fields[2] + ", 时间: " + fields[3]);
                }
            }
        } else {
            System.out.println("获取通知失败: " + response.substring(4));
        }
    }

    private void markNoticeAsRead() {
        System.out.print("请输入通知ID: ");
        String noticeId = scanner.nextLine().trim();

        String request = "mark_read|" + currentUserId + "|" + noticeId;
        String response = sendRequest(request);
        handleResponse(response, "标记已读");
    }

    // ==================== 个人信息 ====================
    private void handleProfile() {
        while (true) {
            System.out.println("\n========== 个人信息 ==========");
            System.out.println("1. 查看个人信息");
            System.out.println("2. 修改个人信息");
            System.out.println("0. 返回上级菜单");
            System.out.print("请选择: ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    viewProfile();
                    break;
                case "2":
                    updateProfile();
                    break;
                case "0":
                    return;
                default:
                    System.out.println("无效选择，请重新输入");
            }
        }
    }

    private void viewProfile() {
        String response = sendRequest("get_user_info|" + currentUserId);
        if (response.startsWith("200")) {
            String[] parts = response.split("\\|");
            System.out.println("\n========== 个人信息 ==========");
            System.out.println("用户ID: " + parts[1]);
            System.out.println("用户名: " + parts[2]);
            System.out.println("昵称: " + parts[3]);
            System.out.println("邮箱: " + parts[4]);
            System.out.println("角色: " + (parts[5].equals("admin") ? "管理员" : "普通用户"));
        } else {
            System.out.println("获取信息失败: " + response.substring(4));
        }
    }

    private void updateProfile() {
        System.out.print("新用户名: ");
        String username = scanner.nextLine().trim();

        System.out.print("新密码: ");
        String password = scanner.nextLine().trim();

        System.out.print("新昵称: ");
        String nickname = scanner.nextLine().trim();

        System.out.print("新邮箱: ");
        String email = scanner.nextLine().trim();

        String request = "update_user_info|" + currentUserId + "|" + username + "|" + password + "|" + nickname + "|" + email;
        String response = sendRequest(request);
        handleResponse(response, "修改信息");
    }

    // ==================== 用户管理（管理员）====================
    private void handleUserManagement() {
        while (true) {
            System.out.println("\n========== 用户管理 ==========");
            System.out.println("1. 查看所有用户");
            System.out.println("2. 冻结/解冻用户");
            System.out.println("3. 删除用户");
            System.out.println("0. 返回上级菜单");
            System.out.print("请选择: ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    viewAllUsers();
                    break;
                case "2":
                    freezeOrUnfreezeUser();
                    break;
                case "3":
                    deleteUser();
                    break;
                case "0":
                    return;
                default:
                    System.out.println("无效选择，请重新输入");
            }
        }
    }

    private void viewAllUsers() {
        String response = sendRequest("show_all_users|" + currentUserId);
        if (response.startsWith("200")) {
            String message = response.substring(4);
            if ("暂无用户数据".equals(message)) {
                System.out.println(message);
            } else {
                String[] users = message.split("\\|");
                System.out.println("\n用户列表:");
                for (int i = 1; i < users.length; i++) {
                    String[] fields = users[i].split(",");
                    System.out.println("[" + fields[0] + "] " + fields[1] + " (" + fields[2] + ")");
                    System.out.println("    角色: " + fields[3] + ", 状态: " + fields[4]);
                }
            }
        } else {
            System.out.println("获取用户列表失败: " + response.substring(4));
        }
    }

    private void freezeOrUnfreezeUser() {
        System.out.print("请输入用户ID: ");
        String userId = scanner.nextLine().trim();

        String request = "freeze_user|" + currentUserId + "|" + userId;
        String response = sendRequest(request);
        handleResponse(response, "操作");
    }

    private void deleteUser() {
        System.out.print("请输入要删除的用户ID: ");
        String userId = scanner.nextLine().trim();

        System.out.print("确认删除？(y/n): ");
        String confirm = scanner.nextLine().trim();
        if ("y".equalsIgnoreCase(confirm)) {
            String request = "delete_user|" + currentUserId + "|" + userId;
            String response = sendRequest(request);
            handleResponse(response, "删除用户");
        } else {
            System.out.println("已取消删除");
        }
    }

    // ==================== 工具方法 ====================
    private void displayTasks(String message) {
        String[] tasks = message.split("\\|");
        System.out.println("\n任务列表:");
        for (int i = 1; i < tasks.length; i++) {
            String[] fields = tasks[i].split(",");
            System.out.println("  [" + fields[0] + "] " + fields[1]);
            System.out.println("      内容: " + fields[2]);
            System.out.println("      项目ID: " + fields[3] + ", 负责人: " + fields[4]);
            System.out.println("      优先级: " + fields[5] + ", 状态: " + fields[6]);
            System.out.println("      截止日期: " + fields[7]);
        }
    }

    private String sendRequest(String request) {
        try {
            writer.println(request);
            String response = reader.readLine();
            return response;
        } catch (IOException e) {
            System.err.println("通信失败: " + e.getMessage());
            return "500|通信错误";
        }
    }

    private void handleResponse(String response, String operation) {
        if (response.startsWith("200")) {
            String message = response.substring(4);
            System.out.println(operation + "成功: " + message);
        } else {
            String message = response.substring(4);
            System.out.println(operation + "失败: " + message);
        }
    }

    private void close() {
        try {
            if (scanner != null) scanner.close();
            if (writer != null) writer.close();
            if (reader != null) reader.close();
            if (socket != null && !socket.isClosed()) socket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
