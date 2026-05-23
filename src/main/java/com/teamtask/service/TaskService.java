package com.teamtask.service;

import com.teamtask.entity.Task;

import java.util.List;

public interface TaskService {
    int addTask(Task task);
    int deleteTask(int id);
    int ObtainTask(int tid,int uid);
    int updateTask(Task task);
    Task findById(int id);
    List<Task> findByProjectId(int projectId);
    List<Task> findByAssignedTo(int uid);
    List<Task> findAll();
}
