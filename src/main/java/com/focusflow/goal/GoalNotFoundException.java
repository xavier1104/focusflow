package com.focusflow.goal;

public class GoalNotFoundException extends RuntimeException {
    public GoalNotFoundException(String message){
        super(message);
    }
}
