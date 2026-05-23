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
public class Project {
    private Integer id;
    private String name;
    private String description;
    private Integer createBy;
    private Date createTime;
}
