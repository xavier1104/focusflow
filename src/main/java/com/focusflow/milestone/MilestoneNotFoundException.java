package com.focusflow.milestone;

public class MilestoneNotFoundException extends RuntimeException {
    public MilestoneNotFoundException(){
        super("找不到里程碑");
    }
    public MilestoneNotFoundException(String message){
        super(message);
    }
}
