package com.teamtask.dao;

import com.teamtask.entity.Project;

import java.util.List;

public interface ProjectDao {
    int insertProject(Project project);
    int deleteProject(int id);
    Project findById(int id);
    Project findByName(String name);
    List<Project> findAll();

}
