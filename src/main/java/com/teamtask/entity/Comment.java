package com.teamtask.entity;

import lombok.*;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Comment {
    private Integer id;
    private Integer taskId;
    private Integer userId;
    private String content;
    private Date createTime;
}
