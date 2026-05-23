package com.teamtask.entity;

import com.teamtask.entity.enums.Priority;
import com.teamtask.entity.enums.TaskStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Task {
    private Integer id;
    private String title;
    private String content;
    private Integer projectId;
    private Integer assignedTo;
    private Priority priority;
    private TaskStatus status;
    private Date createTime;
    private Date deadline;
}
