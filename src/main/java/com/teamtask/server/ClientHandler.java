package com.teamtask.server;

import com.teamtask.controller.UserController;
import com.teamtask.controller.ProjectController;
import com.teamtask.controller.TaskController;
import com.teamtask.controller.AnnouncementController;
import com.teamtask.controller.NoticeController;

import java.io.*;
import java.net.Socket;

public class ClientHandler implements Runnable{
    private Socket socket;
    private UserController userController;
    private ProjectController projectController;
    private TaskController taskController;
    private AnnouncementController announcementController;
    private NoticeController noticeController;

    public ClientHandler(Socket socket){
        this.socket = socket;
        userController = new UserController();
        projectController = new ProjectController();
        taskController = new TaskController();
        announcementController = new AnnouncementController();
        noticeController = new NoticeController();
    }

    @Override
    public void run() {
        try(BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter writer = new PrintWriter(socket.getOutputStream(),true);){
            String request;
            while ((request = reader.readLine()) != null) {
                System.out.println("[收到] " + request);
                String response = dispatch(request);
                writer.println(response);
                System.out.println("[回复] " + response);
            }

        }catch (IOException e){
            e.printStackTrace();
        }
    }

    //请求转命令
    private String dispatch(String request){
        String[] parts = request.split("\\|");
        String command = parts[0];
        switch (command){
            case "register":
                return userController.register(parts);
            case "login":
                return userController.login(parts);
            case "logout":
                return userController.logout(parts);
            case "get_user_info":
                return userController.getUserInfo(parts);
            case "update_user_info":
                return userController.updateUserInfo(parts);
            case "show_all_users":
                return userController.showAllUsers(parts);
            case "freeze_user":
                return userController.freezeUser(parts);
            case "delete_user":
                return userController.deleteUser(parts);

            case "create_project":
                return projectController.createProject(parts);
            case "get_all_projects":
                return projectController.getAllProjects(parts);
            case "get_project_detail":
                return projectController.getProjectDetail(parts);

            case "create_task":
                return taskController.createTask(parts);
            case "get_project_tasks":
                return taskController.getProjectTasks(parts);
            case "get_my_tasks":
                return taskController.getMyTasks(parts);
            case "assign_task":
                return taskController.assignTask(parts);
            case "update_task_status":
                return taskController.updateTaskStatus(parts);
            case "delete_task":
                return taskController.deleteTask(parts);
            case "add_comment":
                return taskController.addComment(parts);
            case "get_comments":
                return taskController.getComments(parts);

            case "create_announcement":
                return announcementController.createAnnouncement(parts);
            case "get_all_announcements":
                return announcementController.getAllAnnouncements(parts);

            case "get_my_notices":
                return noticeController.getMyNotices(parts);
            case "mark_read":
                return noticeController.markAsRead(parts);

        }
        return "400|未知命令";
    }
}
