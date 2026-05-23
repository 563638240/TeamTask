package com.teamtask.service.impl;

import com.teamtask.dao.ProjectDao;
import com.teamtask.dao.impl.ProjectDaoImpl;
import com.teamtask.entity.Project;
import com.teamtask.service.ProjectService;

import java.util.List;

public class ProjectServiceImpl implements ProjectService {
    private ProjectDao projectDao;

    public ProjectServiceImpl(){
        projectDao = new ProjectDaoImpl();
    }
    @Override
    public int addProject(Project project) {
        if (project == null) {
            return -1;
        }
        return projectDao.insertProject(project);
    }

    @Override
    public Project findById(int id) {
        return projectDao.findById(id);
    }

    @Override
    public List<Project> findAll() {
        return projectDao.findAll();
    }
}
