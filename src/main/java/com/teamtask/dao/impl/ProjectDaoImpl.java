package com.teamtask.dao.impl;

import com.teamtask.dao.ProjectDao;
import com.teamtask.entity.Project;
import com.teamtask.util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProjectDaoImpl implements ProjectDao {
    @Override
    public int insertProject(Project project) {
        int result = 0;
        String sql = "insert into project values(null,?,?,?,now())";
        try(Connection c = DBUtil.getConnection();
            PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);){
            ps.setString(1,project.getName());
            ps.setString(2,project.getDescription());
            ps.setInt(3,project.getCreateBy());
            result = ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            if(rs.next()){
                project.setId(rs.getInt(1));
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return result;
    }

    @Override
    public int deleteProject(int id) {
        int result = 0;
        String sql = "delete from project where id = ?";
        try(Connection c = DBUtil.getConnection();
        PreparedStatement ps = c.prepareStatement(sql);){
            ps.setInt(1,id);
            result = ps.executeUpdate();
        }catch (SQLException e){
            e.printStackTrace();
        }
        return result;
    }

    @Override
    public Project findById(int id) {
        Project project = null;
        String sql = "select * from project where id = ?";
        try(Connection c = DBUtil.getConnection();
            PreparedStatement ps = c.prepareStatement(sql);){
            ps.setInt(1,id);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                project = Project.builder()
                        .id(rs.getInt("id"))
                        .name(rs.getString("name"))
                        .description(rs.getString("description"))
                        .createBy(rs.getInt("created_by"))
                        .createTime(rs.getTimestamp("create_time"))
                        .build();
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return project;
    }

    @Override
    public Project findByName(String name) {
        Project project = null;
        String sql = "select * from project where name = ?";
        try(Connection c = DBUtil.getConnection();
            PreparedStatement ps = c.prepareStatement(sql);){
            ps.setString(1,name);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                project = Project.builder()
                        .id(rs.getInt("id"))
                        .name(rs.getString("name"))
                        .description(rs.getString("description"))
                        .createBy(rs.getInt("created_by"))
                        .createTime(rs.getTimestamp("create_time"))
                        .build();
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return project;
    }

    @Override
    public List<Project> findAll() {
        List<Project> projects = new ArrayList<>();
        String sql = "select * from project";
        try(Connection c = DBUtil.getConnection();
            PreparedStatement ps = c.prepareStatement(sql);){
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                Project project = Project.builder()
                        .id(rs.getInt("id"))
                        .name(rs.getString("name"))
                        .description(rs.getString("description"))
                        .createBy(rs.getInt("created_by"))
                        .createTime(rs.getTimestamp("create_time"))
                        .build();
                projects.add(project);
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return projects;
    }
}
