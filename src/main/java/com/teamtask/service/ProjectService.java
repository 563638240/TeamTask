package com.teamtask.service;

import com.teamtask.entity.Project;

import java.util.List;

public interface ProjectService {
    Project findById(int id);
    List<Project> findAll();
    int addProject(Project project);

}
