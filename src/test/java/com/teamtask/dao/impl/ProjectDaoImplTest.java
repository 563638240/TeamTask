package com.teamtask.dao.impl;

import com.teamtask.dao.ProjectDao;
import com.teamtask.entity.Project;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

public class ProjectDaoImplTest {
    private static ProjectDao projectDao;

    @BeforeAll
    public static void init() {
        projectDao = new ProjectDaoImpl();
    }

    @Test
    public void insertProject() {
        Project project = Project.builder()
                .name("test")
                .description("test")
                .createBy(1)
                .build();
        int result = projectDao.insertProject(project);
        System.out.println(project.getId());
        assert result == 1;
    }

    @Test
    public void deleteProject() {
        int result = projectDao.deleteProject(2);
        assert result == 1;
    }

    @Test
    public void findProjectById() {
        Project project = projectDao.findById(3);
        System.out.println(project);
        assert project != null;
    }
}
