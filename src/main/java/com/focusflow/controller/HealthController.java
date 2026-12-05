package com.focusflow.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.focusflow.common.ApiResponse;
import com.focusflow.common.HealthData;
@RestController 
public class HealthController {
    @GetMapping ("/api/v1/health")
    public ApiResponse<HealthData> health(){
        
        return ApiResponse.success("FocusFlow歡迎你", new HealthData("FocusFlow", "1.0.0", "UP"));
    }
}
