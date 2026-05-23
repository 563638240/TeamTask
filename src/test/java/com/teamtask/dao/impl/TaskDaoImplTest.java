package com.teamtask.dao.impl;

import com.teamtask.dao.TaskDao;
import com.teamtask.entity.Task;
import com.teamtask.entity.enums.Priority;
import com.teamtask.entity.enums.TaskStatus;
import org.junit.jupiter.api.Test;

import java.util.Date;

public class TaskDaoImplTest {
    private TaskDao taskDao = new TaskDaoImpl();
    @Test
    public void insertTest() {
        Task task = Task.builder()
                .title("test")
                .content("test")
                .projectId(0)
                .assignedTo(1)
                .priority(Priority.LOW)
                .status(TaskStatus.DONE)
                .createTime(new Date())
                .deadline(new Date())
                .build();
        int result = taskDao.insertTask(task);
        assert result == 1;
    }

    @Test
    public void findByIdTest() {
        Task task = taskDao.findById(1);
        System.out.println(task);
        assert task != null;
    }
}
