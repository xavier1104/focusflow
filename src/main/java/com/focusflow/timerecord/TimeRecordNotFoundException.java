package com.focusflow.timerecord;

public class TimeRecordNotFoundException extends RuntimeException {
    public TimeRecordNotFoundException(){
        super("找不到時間紀錄");
    }

    public TimeRecordNotFoundException(String message){
        super(message);
    }
}
