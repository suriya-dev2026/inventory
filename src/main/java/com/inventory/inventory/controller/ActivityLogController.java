package com.inventory.inventory.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import com.inventory.inventory.messages.ActivityLogMessage;
import com.inventory.inventory.messages.ProductMessage;
import com.inventory.inventory.pojo.ActivityLogPojo;
import com.inventory.inventory.response.ApiResponse;
import com.inventory.inventory.service.ActivityLogService;

@RestController
public class ActivityLogController {

    @Autowired
    private ActivityLogService activityLogService;


    @GetMapping("/activity/log")
    public ResponseEntity<ApiResponse> getAllActivityLogs(){
        try{
            List<ActivityLogPojo> activityLog = activityLogService.getAllActivityLogs();
            if(activityLog == null || activityLog.isEmpty()){
                ApiResponse errorResponse = new ApiResponse("error",ProductMessage.PRODUCT, 400);
                return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
            }
            ApiResponse response = new ApiResponse("error",ProductMessage.LOAD_PRODUCTS, 400);
            response.setData(activityLog);
            return new ResponseEntity<>(response,HttpStatus.OK);
        }
        catch(Exception e){
            ApiResponse response = new ApiResponse("error",e.getMessage(), 400);
            return new ResponseEntity<>(response,HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/activity/log/id/{id}")
    public ResponseEntity<ApiResponse> getActivityLogById(@PathVariable Long id){
        try{
            ActivityLogPojo activityLogPojo = activityLogService.getActivityLogById(id);
            if(activityLogPojo == null ){
                ApiResponse errorResponse = new ApiResponse("error",ActivityLogMessage.ACTIVITY_LOG, 400);
                return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
            }
            ApiResponse response = new ApiResponse("error",ActivityLogMessage.ACTIVITY_LOG_ID, 400);
            response.setRequestInfo(activityLogPojo);
            return new ResponseEntity<>(response,HttpStatus.OK);
        }
        catch(Exception e){
            ApiResponse response = new ApiResponse("error",e.getMessage(), 400);
            return new ResponseEntity<>(response,HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/activity/log/{entityName}")
    public ResponseEntity<ApiResponse> getActivityLogById(@PathVariable String entityName){
        try{
            List<ActivityLogPojo> activityLogPojo = activityLogService.getActivityByEntity(entityName);
            if(activityLogPojo == null || activityLogPojo.isEmpty() ){
                ApiResponse errorResponse = new ApiResponse("error",ActivityLogMessage.ACTIVITY_LOG, 400);
                return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
            }
            ApiResponse response = new ApiResponse("error",ActivityLogMessage.ACTIVITY_LOG_NAME, 400);
            response.setData(activityLogPojo);
            return new ResponseEntity<>(response,HttpStatus.OK);
        }
        catch(Exception e){
            ApiResponse response = new ApiResponse("error",e.getMessage(), 400);
            return new ResponseEntity<>(response,HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/log/id/{userId}")
    public ResponseEntity<ApiResponse> getLogById(@PathVariable Integer userId){
        try{
            List<ActivityLogPojo> activityLogPojo = activityLogService.getLogById(userId);
            if(activityLogPojo == null ){
                ApiResponse errorResponse = new ApiResponse("error",ActivityLogMessage.ACTIVITY_LOG, 400);
                return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
            }
            ApiResponse response = new ApiResponse("success",ActivityLogMessage.ACTIVITY_LOG_ID, 400);
            response.setData(activityLogPojo);
            return new ResponseEntity<>(response,HttpStatus.OK);
        }
        catch(Exception e){
            ApiResponse response = new ApiResponse("error",e.getMessage(), 400);
            return new ResponseEntity<>(response,HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/activity/log/userName/{userName}")
    public ResponseEntity<ApiResponse> getActivityLogByUserName(@PathVariable String userName){
        try{
            List<ActivityLogPojo> activityLogPojo = activityLogService.getActiviyLogByUserName(userName);
            if(activityLogPojo == null ){
                ApiResponse errorResponse = new ApiResponse("error",ActivityLogMessage.ACTIVITY_LOG, 400);
                return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
            }
            ApiResponse response = new ApiResponse("success",ActivityLogMessage.ACTIVITY_LOG_ID, 400);
            response.setData(activityLogPojo);
            return new ResponseEntity<>(response,HttpStatus.OK);
        }
        catch(Exception e){
            ApiResponse response = new ApiResponse("error",e.getMessage(), 400);
            return new ResponseEntity<>(response,HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/activity/log/productName/{productName}")
    public ResponseEntity<ApiResponse> getLogByProductName(@PathVariable String productName) {
        try{
            List<ActivityLogPojo> pojo = activityLogService.getActivityLogByProductName(productName);
            if(pojo == null || pojo.isEmpty()){
                ApiResponse response = new ApiResponse("error", ActivityLogMessage.ACTIVITY_LOG_PRODUCT_NAME, 401);
                return new ResponseEntity<>(response,HttpStatus.BAD_REQUEST);   
            } 
            ApiResponse response = new ApiResponse("success", ActivityLogMessage.ACTIVITY_LOG_NAME, 401);
            response.setData(pojo);
            return new ResponseEntity<>(response,HttpStatus.BAD_REQUEST); 
        }
        catch(Exception e){
            ApiResponse response = new ApiResponse("error",e.getMessage(), 400);
            return new ResponseEntity<>(response,HttpStatus.BAD_REQUEST);
        }
    }
}
