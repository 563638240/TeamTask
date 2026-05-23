package com.teamtask.entity.enums;

public enum Role {

    USER("user","普通用户"),
    ADMIN("admin","管理员");

    private String code;
    private String display;

    Role(String code, String display) {
        this.code = code;
        this.display = display;
    }

    public static Role findByCode(String code) {
        for(Role role : Role.values()){
            if (role.code.equals(code)){
                return role;
            }
        }
        return USER;
    }

    public String getCode() {
        return code;
    }
    public String getDisplay() {
        return display;
    }
}
