package com.teamtask.dao.impl;

import com.teamtask.dao.NoticeDao;
import com.teamtask.entity.Notice;
import com.teamtask.util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class NoticeDaoImpl implements NoticeDao {
    @Override
    public int insertNotice(Notice notice) {
        int result = 0;
        String sql = "insert into notice values(null,?,?,?,now())";
        try(Connection c = DBUtil.getConnection();
            PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);){
            ps.setInt(1,notice.getUserId());
            ps.setString(2,notice.getContent());
            ps.setShort(3,notice.getIsRead());
            result = ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            if(rs.next()){
                notice.setId(rs.getInt(1));
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return result;
    }

    @Override
    public int updateNotice(Notice notice) {
        int result = 0;
        String sql = "update notice set is_read = ? where id = ?";
        try(Connection c = DBUtil.getConnection();
            PreparedStatement ps = c.prepareStatement(sql);){
            ps.setShort(1,notice.getIsRead());
            ps.setInt(2,notice.getId());
            result = ps.executeUpdate();
        }catch (SQLException e){
            e.printStackTrace();
        }
        return result;
    }

    @Override
    public int deleteNotice(int id) {
        int result = 0;
        String sql = "delete from notice where id = ?";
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
    public Notice findById(int id) {
        Notice notice = null;
        String sql = "select * from notice where id = ?";
        try(Connection c = DBUtil.getConnection();
            PreparedStatement ps = c.prepareStatement(sql);){
            ps.setInt(1,id);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                notice = Notice.builder()
                        .id(rs.getInt(1))
                        .userId(rs.getInt(2))
                        .content(rs.getString(3))
                        .isRead(rs.getShort(4))
                        .createTime(rs.getTimestamp(5))
                        .build();
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return notice;
    }

    @Override
    public List<Notice> findByUserId(int userId) {
        List<Notice> noticeList = new ArrayList<>();
        String sql = "select * from notice where user_id = ?";
        try(Connection c = DBUtil.getConnection();
            PreparedStatement ps = c.prepareStatement(sql);){
            ps.setInt(1,userId);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                Notice notice = Notice.builder()
                        .id(rs.getInt(1))
                        .userId(rs.getInt(2))
                        .content(rs.getString(3))
                        .isRead(rs.getShort(4))
                        .createTime(rs.getTimestamp(5))
                        .build();
                noticeList.add(notice);
            }

        }catch (SQLException e){
            e.printStackTrace();
        }
        return noticeList;
    }

    @Override
    public List<Notice> findAll() {
        List<Notice> noticeList = new ArrayList<>();
        String sql = "select * from notice";
        try(Connection c = DBUtil.getConnection();
            PreparedStatement ps = c.prepareStatement(sql);){
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                Notice notice = Notice.builder()
                        .id(rs.getInt(1))
                        .userId(rs.getInt(2))
                        .content(rs.getString(3))
                        .isRead(rs.getShort(4))
                        .createTime(rs.getTimestamp(5))
                        .build();
                noticeList.add(notice);
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return noticeList;
    }
}
