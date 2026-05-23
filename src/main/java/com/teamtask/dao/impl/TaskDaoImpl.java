package com.teamtask.dao.impl;

import com.teamtask.dao.TaskDao;
import com.teamtask.entity.Task;
import com.teamtask.entity.enums.Priority;
import com.teamtask.entity.enums.TaskStatus;
import com.teamtask.util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TaskDaoImpl implements TaskDao {
    @Override
    public int insertTask(Task task) {
        int result = 0;
        String sql = "insert into task values(null,?,?,?,?,?,?,now(),?)";
        try(Connection c = DBUtil.getConnection();
            PreparedStatement ps = c.prepareStatement(sql,PreparedStatement.RETURN_GENERATED_KEYS);){
            ps.setString(1,task.getTitle());
            ps.setString(2,task.getContent());
            ps.setInt(3,task.getProjectId());
            ps.setInt(4,task.getAssignedTo());
            ps.setString(5,task.getPriority().getCode());
            ps.setString(6,task.getStatus().getCode());
            ps.setDate(7,new java.sql.Date(task.getDeadline().getTime()));
            result = ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                task.setId(rs.getInt(1));
            }
        }catch(SQLException e){
            e.printStackTrace();
        }
        return result;
    }

    @Override
    public int updateTask(Task task) {
        int result = 0;
        String sql = "update task set title = ?, content = ?, project_id = ?, assigned_to = ?, priority = ?, status = ?, deadline = ? where id = ?";
        try(Connection c = DBUtil.getConnection();
        PreparedStatement ps = c.prepareStatement(sql)){
            ps.setString(1,task.getTitle());
            ps.setString(2,task.getContent());
            ps.setInt(3,task.getProjectId());
            ps.setInt(4,task.getAssignedTo());
            ps.setString(5,task.getPriority().getCode());
            ps.setString(6,task.getStatus().getCode());
            ps.setDate(7,new java.sql.Date(task.getDeadline().getTime()));
            ps.setInt(8,task.getId());
            result = ps.executeUpdate();
        }catch (SQLException e){
            e.printStackTrace();
        }
        return result;
    }

    @Override
    public int deleteTask(Integer id) {
        int result = 0;
        String sql = "delete from task where id = ?";
        try(Connection c = DBUtil.getConnection();
            PreparedStatement ps = c.prepareStatement(sql);){
            ps.setInt(1,id);
            result = ps.executeUpdate();
        }catch(SQLException e){
            e.printStackTrace();
        }
        return result;
    }

    @Override
    public Task findById(Integer id) {
        Task task = null;
        String sql = "select * from task where id = ?";
        try(Connection c = DBUtil.getConnection();
            PreparedStatement ps = c.prepareStatement(sql);){
            ps.setInt(1,id);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                task = Task.builder()
                        .id(rs.getInt(1))
                        .title(rs.getString(2))
                        .content(rs.getString(3))
                        .projectId(rs.getInt(4))
                        .assignedTo(rs.getInt(5))
                        .priority(Priority.findByCode(rs.getString(6)))
                        .status(TaskStatus.findByCode(rs.getString(7)))
                        .createTime(rs.getTimestamp(8))
                        .deadline(rs.getTimestamp(9))
                        .build();
            }
        }catch(SQLException e){
            e.printStackTrace();
        }
        return task;
    }

    @Override
    public List<Task> findByProjectId(int projectId) {
        List<Task> taskList = new ArrayList<>();
        String sql = "select * from task where project_id = ?";
        try(Connection c = DBUtil.getConnection();
            PreparedStatement ps = c.prepareStatement(sql);){
            ps.setInt(1,projectId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()){
                Task task = Task.builder()
                        .id(rs.getInt(1))
                        .title(rs.getString(2))
                        .content(rs.getString(3))
                        .projectId(rs.getInt(4))
                        .assignedTo(rs.getInt(5))
                        .priority(Priority.findByCode(rs.getString(6)))
                        .status(TaskStatus.findByCode(rs.getString(7)))
                        .createTime(rs.getTimestamp(8))
                        .deadline(rs.getTimestamp(9))
                        .build();
                taskList.add(task);
            }
        }catch(SQLException e){
            e.printStackTrace();
        }
        return taskList;
    }

    @Override
    public List<Task> findByAssignedTo(int assignedTo) {
        List<Task> taskList = new ArrayList<>();
        String sql = "select * from task where assigned_to = ?";
        try(Connection c = DBUtil.getConnection();
        PreparedStatement ps = c.prepareStatement(sql)){
            ps.setInt(1,assignedTo);
            ResultSet rs = ps.executeQuery();
            while (rs.next()){
                Task task = Task.builder()
                        .id(rs.getInt(1))
                        .title(rs.getString(2))
                        .content(rs.getString(3))
                        .projectId(rs.getInt(4))
                        .assignedTo(rs.getInt(5))
                        .priority(Priority.findByCode(rs.getString(6)))
                        .status(TaskStatus.findByCode(rs.getString(7)))
                        .createTime(rs.getTimestamp(8))
                        .deadline(rs.getTimestamp(9))
                        .build();
                taskList.add(task);
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return taskList;
    }

    @Override
    public List<Task> findAllTask() {
        List<Task> taskList = new ArrayList<>();
        String sql = "select * from task";
        try(Connection c = DBUtil.getConnection();
            PreparedStatement ps = c.prepareStatement(sql);){
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                Task task = Task.builder()
                        .id(rs.getInt(1))
                        .title(rs.getString(2))
                        .content(rs.getString(3))
                        .projectId(rs.getInt(4))
                        .assignedTo(rs.getInt(5))
                        .priority(Priority.findByCode(rs.getString(6)))
                        .status(TaskStatus.findByCode(rs.getString(7)))
                        .createTime(rs.getTimestamp(8))
                        .deadline(rs.getTimestamp(9))
                        .build();
                taskList.add(task);
            }
        }catch(SQLException e){
            e.printStackTrace();
        }
        return taskList;
    }
}
