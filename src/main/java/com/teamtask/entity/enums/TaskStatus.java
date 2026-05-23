package com.teamtask.entity.enums;

public enum TaskStatus {
    TODO("todo",1,"待办"),
    DOING("doing",2,"进行中"),
    DONE("done",3,"已完成");

    private String code;
    private int order;
    private String display;

    TaskStatus(String code,int order,String display){
        this.code=code;
        this.order=order;
        this.display=display;
    }

    public static TaskStatus findByCode(String code){
        for(TaskStatus status:TaskStatus.values()){
            if(status.code.equals(code)){
                return status;
            }
        }
        return TODO;
    }

    public String getCode(){
        return code;
    }
    public int getOrder(){
        return order;
    }
    public String getDisplay(){
        return display;
    }

}
