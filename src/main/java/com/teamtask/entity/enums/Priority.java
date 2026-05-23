package com.teamtask.entity.enums;

public enum Priority {
    LOW("low",1,"低"),
    MEDIUM("medium",2,"中"),
    HIGH("high",3,"高");

    private String code;
    private Integer level;
    private String display;

    Priority(String code,int level,String display){
        this.code=code;
        this.level=level;
        this.display=display;
    }

    public static Priority findByCode(String code){
        for(Priority p : Priority.values()){
            if(p.code.equals(code)){
                return p;
            }
        }
        return LOW;
    }

    public String getCode() {
        return code;
    }
    public Integer getLevel() {
        return level;
    }
    public String getDisplay() {
        return display;
    }

}
