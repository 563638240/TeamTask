package com.teamtask.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Notice {
    private Integer id;
    private Integer userId;
    private String content;
    private Short isRead;
    private Date createTime;
}
