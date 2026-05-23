package com.teamtask.controller;

import com.teamtask.entity.Task;
import com.teamtask.entity.User;
import com.teamtask.entity.enums.Priority;
import com.teamtask.entity.enums.TaskStatus;
import com.teamtask.server.SessionManager;
import com.teamtask.service.CommentService;
import com.teamtask.service.TaskService;
import com.teamtask.service.impl.CommentServiceImpl;
import com.teamtask.service.impl.TaskServiceImpl;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class TaskController {
    private TaskService taskService = new TaskServiceImpl();
    private CommentService commentService = new CommentServiceImpl();

    /**
     * 创建任务（必须在某个项目下）
     * 格式: CREATE_TASK|userId|title|content|projectId|priority|deadline|assignedTo
     */
    public String createTask(String[] parts) {
        if (parts.length != 8) {
            return "400|参数不足";
        }

        Integer userId = Integer.parseInt(parts[1]);
        User user = SessionManager.getCurrentUser(userId);

        if (user == null) {
            return "400|用户未登录";
        }

        try {
            String title = parts[2];
            String content = parts[3];
            Integer projectId = Integer.parseInt(parts[4]);
            Priority priority = Priority.findByCode(parts[5]);
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            Date deadline = sdf.parse(parts[6]);
            Integer assignedTo = Integer.parseInt(parts[7]);

            Task task = Task.builder()
                    .title(title)
                    .content(content)
                    .projectId(projectId)
                    .assignedTo(assignedTo)
                    .priority(priority)
                    .status(TaskStatus.TODO)
                    .createTime(new Date())
                    .deadline(deadline)
                    .build();

            int result = taskService.addTask(task);
            if (result == 1) {
                return "200|任务创建成功|" + task.getId();
            } else {
                return "500|任务创建失败";
            }
        } catch (Exception e) {
            return "400|日期格式错误，请使用 yyyy-MM-dd";
        }
    }

    /**
     * 查看项目下的所有任务
     * 格式: GET_PROJECT_TASKS|userId|projectId
     */
    public String getProjectTasks(String[] parts) {
        if (parts.length != 3) {
            return "400|参数不足";
        }

        Integer userId = Integer.parseInt(parts[1]);
        User user = SessionManager.getCurrentUser(userId);

        if (user == null) {
            return "400|用户未登录";
        }

        Integer projectId = Integer.parseInt(parts[2]);
        List<Task> tasks = taskService.findByProjectId(projectId);

        if (tasks == null || tasks.isEmpty()) {
            return "200|该项目暂无任务";
        }

        return formatTaskList("项目任务列表", tasks);
    }

    /**
     * 查看我的任务（当前用户承接的所有任务，跨项目）
     * 格式: GET_MY_TASKS|userId
     */
    public String getMyTasks(String[] parts) {
        if (parts.length < 2) {
            return "400|参数不足";
        }

        Integer userId = Integer.parseInt(parts[1]);
        User user = SessionManager.getCurrentUser(userId);

        if (user == null) {
            return "400|用户未登录";
        }

        List<Task> tasks = taskService.findByAssignedTo(userId);
        if (tasks == null || tasks.isEmpty()) {
            return "200|你还没有承接任何任务";
        }

        return formatTaskList("我的任务", tasks);
    }

    /**
     * 领取任务（将未分配的任务分配给自己）
     * 格式: ASSIGN_TASK|userId|taskId
     */
    public String assignTask(String[] parts) {
        if (parts.length != 3) {
            return "400|参数不足";
        }

        Integer userId = Integer.parseInt(parts[1]);
        User user = SessionManager.getCurrentUser(userId);

        if (user == null) {
            return "400|用户未登录";
        }

        Integer taskId = Integer.parseInt(parts[2]);
        Task task = taskService.findById(taskId);

        if (task == null) {
            return "400|任务不存在";
        }

        if (task.getAssignedTo() != null && task.getAssignedTo() != 0) {
            return "400|任务已被领取";
        }

        int result = taskService.ObtainTask(taskId, userId);
        if (result == 1) {
            return "200|任务领取成功";
        } else {
            return "500|任务领取失败";
        }
    }

    /**
     * 更新任务状态
     * 格式: UPDATE_TASK_STATUS|userId|taskId|newStatus
     */
    public String updateTaskStatus(String[] parts) {
        if (parts.length != 4) {
            return "400|参数不足";
        }

        Integer userId = Integer.parseInt(parts[1]);
        User user = SessionManager.getCurrentUser(userId);

        if (user == null) {
            return "400|用户未登录";
        }

        Integer taskId = Integer.parseInt(parts[2]);
        Task task = taskService.findById(taskId);

        if (task == null) {
            return "400|任务不存在";
        }

        if (!task.getAssignedTo().equals(userId)) {
            return "403|只能更新自己承接的任务";
        }

        TaskStatus newStatus = TaskStatus.findByCode(parts[3]);
        task.setStatus(newStatus);

        int result = taskService.updateTask(task);
        if (result == 1) {
            return "200|状态更新成功";
        } else {
            return "500|状态更新失败";
        }
    }

    /**
     * 删除任务
     * 格式: DELETE_TASK|userId|taskId
     */
    public String deleteTask(String[] parts) {
        if (parts.length != 3) {
            return "400|参数不足";
        }

        Integer userId = Integer.parseInt(parts[1]);
        User user = SessionManager.getCurrentUser(userId);

        if (user == null) {
            return "400|用户未登录";
        }

        Integer taskId = Integer.parseInt(parts[2]);
        Task task = taskService.findById(taskId);

        if (task == null) {
            return "400|任务不存在";
        }

        int result = taskService.deleteTask(taskId);
        if (result == 1) {
            return "200|任务删除成功";
        } else {
            return "500|任务删除失败";
        }
    }

    /**
     * 添加评论
     * 格式: ADD_COMMENT|userId|taskId|content
     */
    public String addComment(String[] parts) {
        if (parts.length != 4) {
            return "400|参数不足";
        }

        Integer userId = Integer.parseInt(parts[1]);
        User user = SessionManager.getCurrentUser(userId);

        if (user == null) {
            return "400|用户未登录";
        }

        Integer taskId = Integer.parseInt(parts[2]);
        String content = parts[3];

        com.teamtask.entity.Comment comment = com.teamtask.entity.Comment.builder()
                .taskId(taskId)
                .userId(userId)
                .content(content)
                .createTime(new Date())
                .build();

        int result = commentService.addComment(comment);
        if (result == 1) {
            return "200|评论添加成功";
        } else {
            return "500|评论添加失败";
        }
    }

    /**
     * 查看任务评论
     * 格式: GET_COMMENTS|userId|taskId
     */
    public String getComments(String[] parts) {
        if (parts.length != 3) {
            return "400|参数不足";
        }

        Integer userId = Integer.parseInt(parts[1]);
        User user = SessionManager.getCurrentUser(userId);

        if (user == null) {
            return "400|用户未登录";
        }

        Integer taskId = Integer.parseInt(parts[2]);
        List<com.teamtask.entity.Comment> comments = commentService.findByTaskId(taskId);

        if (comments == null || comments.isEmpty()) {
            return "200|暂无评论";
        }

        StringBuilder sb = new StringBuilder("200|评论列表");
        for (com.teamtask.entity.Comment comment : comments) {
            sb.append("|")
                    .append(comment.getId())
                    .append(",")
                    .append(comment.getUserId())
                    .append(",")
                    .append(comment.getContent())
                    .append(",")
                    .append(comment.getCreateTime());
        }
        return sb.toString();
    }

    /**
     * 格式化任务列表
     */
    private String formatTaskList(String title, List<Task> tasks) {
        StringBuilder sb = new StringBuilder("200|").append(title);
        for (Task task : tasks) {
            sb.append("|")
                    .append(task.getId())
                    .append(",")
                    .append(task.getTitle())
                    .append(",")
                    .append(task.getContent())
                    .append(",")
                    .append(task.getProjectId())
                    .append(",")
                    .append(task.getAssignedTo() == null ? "未分配" : task.getAssignedTo())
                    .append(",")
                    .append(task.getPriority().getDisplay())
                    .append(",")
                    .append(task.getStatus().getDisplay())
                    .append(",")
                    .append(task.getDeadline());
        }
        return sb.toString();
    }
}
