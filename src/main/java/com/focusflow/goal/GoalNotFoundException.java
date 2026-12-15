package com.focusflow.goal;

public class GoalNotFoundException extends RuntimeException {
    public GoalNotFoundException(){
        super("找不到目標");
    }

    public GoalNotFoundException(String message){
        super(message);
    }
}
