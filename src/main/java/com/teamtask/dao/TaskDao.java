package com.teamtask.dao;

import com.teamtask.entity.Task;

import java.util.List;

public interface TaskDao {
    int insertTask(Task task);
    int updateTask(Task task);
    int deleteTask(Integer id);
    Task findById(Integer id);
    List<Task> findByProjectId(int projectId);
    List<Task> findByAssignedTo(int assignedTo);
    List<Task> findAllTask();
}
