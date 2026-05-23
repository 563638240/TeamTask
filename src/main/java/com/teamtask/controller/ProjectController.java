package com.teamtask.controller;

import com.teamtask.entity.Project;
import com.teamtask.entity.User;
import com.teamtask.server.SessionManager;
import com.teamtask.service.ProjectService;
import com.teamtask.service.impl.ProjectServiceImpl;

import java.util.List;

public class ProjectController {
    private ProjectService projectService = new ProjectServiceImpl();

    /**
     * 创建项目
     * 格式: CREATE_PROJECT|userId|name|description
     */
    public String createProject(String[] parts) {
        if (parts.length != 4) {
            return "400|参数不足";
        }

        Integer userId = Integer.parseInt(parts[1]);
        User user = SessionManager.getCurrentUser(userId);

        if (user == null) {
            return "400|用户未登录";
        }

        String name = parts[2];
        String description = parts[3];

        Project project = Project.builder()
                .name(name)
                .description(description)
                .createBy(userId)
                .build();

        int result = projectService.addProject(project);
        if (result == 1) {
            return "200|项目创建成功|" + project.getId();
        } else {
            return "500|项目创建失败";
        }
    }

    /**
     * 查看所有项目
     * 格式: GET_ALL_PROJECTS|userId
     */
    public String getAllProjects(String[] parts) {
        if (parts.length < 2) {
            return "400|参数不足";
        }

        Integer userId = Integer.parseInt(parts[1]);
        User user = SessionManager.getCurrentUser(userId);

        if (user == null) {
            return "400|用户未登录";
        }

        List<Project> projects = projectService.findAll();
        if (projects == null || projects.isEmpty()) {
            return "200|暂无项目";
        }

        StringBuilder sb = new StringBuilder("200|项目列表");
        for (Project project : projects) {
            sb.append("|")
                    .append(project.getId())
                    .append(",")
                    .append(project.getName())
                    .append(",")
                    .append(project.getDescription())
                    .append(",")
                    .append(project.getCreateBy())
                    .append(",")
                    .append(project.getCreateTime());
        }
        return sb.toString();
    }

    /**
     * 查看项目详情（包含任务列表）
     * 格式: GET_PROJECT_DETAIL|userId|projectId
     */
    public String getProjectDetail(String[] parts) {
        if (parts.length != 3) {
            return "400|参数不足";
        }

        Integer userId = Integer.parseInt(parts[1]);
        User user = SessionManager.getCurrentUser(userId);

        if (user == null) {
            return "400|用户未登录";
        }

        Integer projectId = Integer.parseInt(parts[2]);
        Project project = projectService.findById(projectId);

        if (project == null) {
            return "400|项目不存在";
        }

        return "200|项目详情|" +
                project.getId() + "|" +
                project.getName() + "|" +
                project.getDescription() + "|" +
                project.getCreateBy() + "|" +
                project.getCreateTime();
    }
}
