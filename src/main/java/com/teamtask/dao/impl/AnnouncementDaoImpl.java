package com.teamtask.dao.impl;

import com.teamtask.dao.AnnouncementDao;
import com.teamtask.entity.Announcement;
import com.teamtask.util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AnnouncementDaoImpl implements AnnouncementDao {
    @Override
    public int insertAnnouncement(Announcement announcement) {
        int result = 0;
        String sql = "insert into announcement values (null,?,now())";
        try(Connection c = DBUtil.getConnection();
            PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);){
            ps.setString(1,announcement.getContent());
            result =  ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                announcement.setId(rs.getInt(1));
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return result;
    }

    @Override
    public int deleteAnnouncement(int id) {
        int result = 0;
        String sql = "delete from announcement where id = ?";
        try(Connection c = DBUtil.getConnection();
            PreparedStatement ps = c.prepareStatement(sql);){
            ps.setInt(1,id);
            result =  ps.executeUpdate();
        }catch (SQLException e){
            e.printStackTrace();
        }
        return result;
    }

    @Override
    public Announcement findById(int id) {
        Announcement announcement = null;
        String sql = "select * from announcement where id = ?";
        try(Connection c = DBUtil.getConnection();
            PreparedStatement ps = c.prepareStatement(sql);){
            ps.setInt(1,id);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                announcement = Announcement.builder()
                        .id(rs.getInt(1))
                        .content(rs.getString(2))
                        .updateTime(rs.getTimestamp(3))
                        .build();
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return announcement;
    }

    @Override
    public List<Announcement> findAll() {
        List<Announcement> announcementList = new ArrayList<>();
        String sql = "select * from announcement";
        try(Connection c = DBUtil.getConnection();
            PreparedStatement ps = c.prepareStatement(sql);){
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                Announcement announcement = Announcement.builder()
                        .id(rs.getInt(1))
                        .content(rs.getString(2))
                        .updateTime(rs.getTimestamp(3))
                        .build();
                announcementList.add(announcement);
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return announcementList;
    }
}
