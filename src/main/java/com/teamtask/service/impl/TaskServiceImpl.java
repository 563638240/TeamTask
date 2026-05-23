package com.teamtask.service.impl;

import com.teamtask.dao.TaskDao;
import com.teamtask.dao.impl.TaskDaoImpl;
import com.teamtask.entity.Task;
import com.teamtask.service.TaskService;

import java.util.List;

public class TaskServiceImpl implements TaskService {
    private TaskDao taskDao;

    public TaskServiceImpl(){
        taskDao = new TaskDaoImpl();
    }

    @Override
    public int addTask(Task task) {
        if (task == null) {
            return -1;
        }
        return taskDao.insertTask(task);
    }

    @Override
    public int deleteTask(int id) {
        return taskDao.deleteTask(id);
    }

    @Override
    public int ObtainTask(int tid,int uid) {
        Task task = taskDao.findById(tid);
        task.setAssignedTo(uid);
        return taskDao.updateTask(task);
    }

    @Override
    public int updateTask(Task task) {
        return taskDao.updateTask(task);
    }

    @Override
    public Task findById(int id) {
        return taskDao.findById(id);
    }

    @Override
    public List<Task> findByProjectId(int projectId) {
        return taskDao.findByProjectId(projectId);
    }

    @Override
    public List<Task> findByAssignedTo(int uid) {
        return taskDao.findByAssignedTo(uid);
    }

    @Override
    public List<Task> findAll() {
        return taskDao.findAllTask();
    }
}
