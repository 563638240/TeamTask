package com.teamtask.entity;

import com.teamtask.entity.enums.Role;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class User {
    private Integer id;
    private String userName;
    private String password;
    private Role role;
    private String nickName;
    private String email;
    private Short status;
    private Date createTime;
}
