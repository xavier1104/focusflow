package com.focusflow.common;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.focusflow.goal.GoalNotFoundException;
import com.focusflow.milestone.MilestoneNotFoundException;
import com.focusflow.timerecord.TimeRecordNotFoundException;
import com.focusflow.goal.GoalCategoryNotFoundException;

@RestControllerAdvice 
public class GlobalExceptionHandler {
    @ExceptionHandler (IllegalArgumentException.class)
    public ResponseEntity<ApiResponse<Void>> handleIllegalArgument(
        IllegalArgumentException exception
    ){
        ApiResponse<Void> response = ApiResponse.error(exception.getMessage());
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(response);
    }

    @ExceptionHandler (GoalNotFoundException.class)
    public ResponseEntity<ApiResponse<Void>> handleGoalNotFound(
        GoalNotFoundException exception
    ){
        ApiResponse<Void> response = ApiResponse.error(exception.getMessage());
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(response);
    }

    @ExceptionHandler (GoalCategoryNotFoundException.class)
    public ResponseEntity<ApiResponse<Void>> handleGoalCatetoryNotFound(
        GoalCategoryNotFoundException exception
    ){
        ApiResponse<Void> response = ApiResponse.error(exception.getMessage());
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(response);
    }

    @ExceptionHandler (MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<Void>> handleValidationException(
        MethodArgumentNotValidException exception
    ){
        String message = exception.getBindingResult()
            .getFieldErrors()
            .stream()
            .findFirst()
            .map(error -> error.getDefaultMessage())
            .orElse("請求驗證失敗");

        return ResponseEntity
            .status(HttpStatus.BAD_REQUEST)
            .body(ApiResponse.error(message));
    }

    @ExceptionHandler (MilestoneNotFoundException.class)
    public ResponseEntity<ApiResponse<Void>> handleMilestoneNotFound(
        MilestoneNotFoundException exception
    ){
        ApiResponse<Void> response = ApiResponse.error(exception.getMessage());
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(response);
    }

    @ExceptionHandler (TimeRecordNotFoundException.class)
    public ResponseEntity<ApiResponse<Void>> handleTimeRecordNotFound(
        TimeRecordNotFoundException exception
    ){
        ApiResponse<Void> response = ApiResponse.error(exception.getMessage());
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(response);
    }
}
