package com.inventory.inventory.service;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.inventory.inventory.Dto.ActivityLogDto;
import com.inventory.inventory.constants.AppConstants;
import com.inventory.inventory.exceptions.RecordNotFoundException;
import com.inventory.inventory.model.ActivityLog;
import com.inventory.inventory.model.User;
import com.inventory.inventory.pojo.ActivityLogPojo;
import com.inventory.inventory.repository.ActivityLogRepository;
import com.inventory.inventory.repository.UserRepository;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

@Service
public class ActivityLogService {

    @Autowired
    private ActivityLogRepository activityLogRepository;

    @Autowired
    private UserRepository userRepository;


    public List<ActivityLogPojo> getAllActivityLogs(){
        List<ActivityLog> activityLog = activityLogRepository.findAll();
        List<ActivityLogPojo> response = new ArrayList<>();
        if(activityLog != null){
            Gson gson = new Gson();
            Type type = new TypeToken<Map<String, Object>>(){}.getType();
            for(ActivityLog activityLogs: activityLog){
                ActivityLogPojo activityLogPojo = new ActivityLogPojo();
                activityLogPojo.setId(activityLogs.getId());
                activityLogPojo.setUserId(activityLogs.getUserId());
                activityLogPojo.setEntityName(activityLogs.getEntityName());
                activityLogPojo.setUserAction(activityLogs.getUserAction());
                if(activityLogs.getUpdatedValue() != null && !activityLogs.getUpdatedValue().isEmpty()){
                    Map<String, Object> updatedValue = gson.fromJson(activityLogs.getUpdatedValue(), type);
                    activityLogPojo.setUpdatedValue(updatedValue);
                }
                if(activityLogs.getExistingValue() != null && !activityLogs.getExistingValue().isEmpty()){
                    Map<String, Object> existingValue = gson.fromJson(activityLogs.getExistingValue(), type);
                    activityLogPojo.setExistingValue(existingValue);
                }
                response.add(activityLogPojo);
            }
        }
        return response;

    }

     //public ActivityLogDto getActivityLogById(Long id){
        // return activityLogRepository.findById(id)
        // .stream()
        // .map(log -> {
        //     ActivityLogDto res = new ActivityLogDto();
        //     res.setId(log.getId());
        //     res.setUserId(log.getUserId());
        //     res.setEntityName(log.getEntityName());
        //     res.setUserAction(log.getUserAction());
        //     res.setExistingValue(jsonUtil.decodeToObject(log.getExistingValue()));
        //     res.setUpdatedValue(jsonUtil.decodeToObject(log.getUpdatedValue()));
        //     return res;
        // })
        // .collect(Collectors.toList());
    //}

    public void addActivityLog(Integer userId,String entityName,String userAction, String existingValue,String updatedValue){
        ActivityLog activityLog = new ActivityLog();
        activityLog.setUserId(userId);
        activityLog.setEntityName(entityName);
        activityLog.setUserAction(userAction);
        activityLog.setExistingValue(existingValue);
        activityLog.setUpdatedValue(updatedValue);
        activityLog.setStatus(AppConstants.ACTIVE);
        activityLogRepository.save(activityLog);
    }
    
    public ActivityLogPojo getActivityLogById(Long id){
        ActivityLog activityLog = activityLogRepository.findById(id).orElseThrow(() -> new RecordNotFoundException("activity id " + id + " is not found"));
        ActivityLogPojo activityLogPojo = new ActivityLogPojo();
        if(activityLog != null){
            Gson gson = new Gson();
            Type type = new TypeToken<Map<String, Object>>(){}.getType();
            if(activityLog.getUpdatedValue() != null && !activityLog.getUpdatedValue().isEmpty()){
                Map<String, Object> updatedProduct = gson.fromJson(activityLog.getUpdatedValue(), type);
                activityLogPojo.setUpdatedValue(updatedProduct);
            }
            if(activityLog.getExistingValue() != null && !activityLog.getExistingValue().isEmpty()){
                Map<String, Object> existingProduct = gson.fromJson(activityLog.getExistingValue(), type);
                activityLogPojo.setExistingValue(existingProduct);
            }
            
            // SupplierPojo updatedProduct = gson.fromJson(activityLog.getUpdatedValue(), SupplierPojo.class);
            // SupplierPojo existingProduct = gson.fromJson(activityLog.getExistingValue(), SupplierPojo.class);
            activityLogPojo.setId(activityLog.getId());
            activityLogPojo.setUserId(activityLog.getUserId());
            activityLogPojo.setEntityName(activityLog.getEntityName());
            activityLogPojo.setUserAction(activityLog.getUserAction());
            System.out.println("Json" + activityLogPojo.getId());
        }
        return activityLogPojo;
    }

    public List<ActivityLogPojo> getActivityByEntity(String entityName){
        List<ActivityLogPojo> response = new ArrayList<>();
        List<ActivityLog> activityLog = activityLogRepository.findByEntityName(entityName);
        if(activityLog.isEmpty()){
            throw new RecordNotFoundException("No record found for this entity "+entityName);
        }
        Gson gson = new Gson();
        Type type = new TypeToken<Map<String, Object>>(){}.getType();
        for(ActivityLog activityLogs:activityLog){
            ActivityLogPojo activityLogPojo = new ActivityLogPojo();
            activityLogPojo.setId(activityLogs.getId());
            activityLogPojo.setUserId(activityLogs.getUserId());
            activityLogPojo.setEntityName(activityLogs.getEntityName());
            activityLogPojo.setUserAction(activityLogs.getUserAction());
            if(activityLogs.getUpdatedValue() != null && !activityLogs.getUpdatedValue().isEmpty()){
                Map<String, Object> updatedValue = gson.fromJson(activityLogs.getUpdatedValue(), type);
                activityLogPojo.setUpdatedValue(updatedValue);   
            }
            if(activityLogs.getExistingValue() != null && !activityLogs.getExistingValue().isEmpty()){
                Map<String, Object> existingValue = gson.fromJson(activityLogs.getExistingValue(), type);
                activityLogPojo.setExistingValue(existingValue);
            }
            response.add(activityLogPojo);
        }
        return response;
    }

    public List<ActivityLogPojo> getLogById(Integer userId){
        List<ActivityLogDto> activityLogDto = activityLogRepository.getActivityLogById(userId);
        List<ActivityLogPojo> activityLogPojo = new ArrayList<>();
        if(activityLogDto == null){
            throw new RecordNotFoundException("log is " +userId+ "not found");
        }
        if(activityLogDto != null){
            Gson gson = new Gson();
            Type type = new TypeToken<Map<String, Object>>(){}.getType();
            for(ActivityLogDto newActivityLog:activityLogDto){
                    ActivityLogPojo newActivityLogPojo = new ActivityLogPojo();
                    newActivityLogPojo.setId(newActivityLog.getId());
                    newActivityLogPojo.setUserId(newActivityLog.getUserId());
                    newActivityLogPojo.setUserName(newActivityLog.getUserName());
                    newActivityLogPojo.setEntityName(newActivityLog.getEntityName());
                    newActivityLogPojo.setUserAction(newActivityLog.getUserAction());
                if(newActivityLog.getUpdatedValue() != null && !newActivityLog.getUpdatedValue().isEmpty()){
                    Map<String, Object> updatedProduct = gson.fromJson(newActivityLog.getUpdatedValue(), type);
                    newActivityLogPojo.setUpdatedValue(updatedProduct);
                }
                if(newActivityLog.getExistingValue() != null && !newActivityLog.getExistingValue().isEmpty()){
                    Map<String, Object> existingValue = gson.fromJson(newActivityLog.getUpdatedValue(), type);
                    newActivityLogPojo.setUpdatedValue(existingValue);
                }
                activityLogPojo.add(newActivityLogPojo);
            }
        }
        return activityLogPojo;
    }

    public List<ActivityLogPojo> getActiviyLogByUserName(String userName){
        User user = userRepository.findByUserName(userName);
        if(user == null){
            throw new RecordNotFoundException("user name " +userName+ " is not found");
        }
        List<ActivityLogDto> activityLogDto = activityLogRepository.getActivityLogById(user.getId());
        List<ActivityLogPojo> response = new ArrayList<>();
        if(activityLogDto != null){
            Gson gson = new Gson();
            Type type = new TypeToken<Map<String, Object>>(){}.getType();
            for(ActivityLogDto activityLogDtos:activityLogDto){
                ActivityLogPojo activityLogPojo = new ActivityLogPojo();
                if(activityLogDtos.getUpdatedValue() != null && !activityLogDtos.getUpdatedValue().isEmpty()){
                    Map<String, Object> updatedProduct = gson.fromJson(activityLogDtos.getUpdatedValue(), type);
                    activityLogPojo.setUpdatedValue(updatedProduct);
                }
                if(activityLogDtos.getExistingValue() != null && !activityLogDtos.getExistingValue().isEmpty()){
                    Map<String, Object> existingProduct = gson.fromJson(activityLogDtos.getExistingValue(), type);
                    activityLogPojo.setExistingValue(existingProduct);
                }
                
                activityLogPojo.setId(activityLogDtos.getId());
                activityLogPojo.setUserId(activityLogDtos.getUserId());
                activityLogPojo.setUserName(activityLogDtos.getUserName());
                activityLogPojo.setEntityName(activityLogDtos.getEntityName());
                activityLogPojo.setUserAction(activityLogDtos.getUserAction());
                response.add(activityLogPojo);
            }
        }
        return response;
    }

    public List<ActivityLogPojo> getActivityLogByProductName(String productName){
        List<ActivityLogDto> activityLog = activityLogRepository.findActivityLogByProductName(productName);
        List<ActivityLogPojo> response = new ArrayList<>();
        if(activityLog == null){
            throw new RecordNotFoundException("product name " +productName+ " is not found");
        }
        Gson gson = new Gson();
        Type type = new TypeToken<Map<String, Object>>(){}.getType();
        for(ActivityLogDto logs:activityLog){
           ActivityLogPojo pojo = new ActivityLogPojo();
            if(logs.getExistingValue() != null && !logs.getExistingValue().isEmpty()){
                    Map<String, Object> existingProduct = gson.fromJson(logs.getExistingValue(), type);
                    pojo.setExistingValue(existingProduct);
            }
            if(logs.getUpdatedValue() != null && !logs.getUpdatedValue().isEmpty()){
                    Map<String, Object> updatedValue = gson.fromJson(logs.getUpdatedValue(), type);
                    pojo.setUpdatedValue(updatedValue);
            }
                pojo.setId(logs.getId());
                pojo.setUserId(logs.getUserId());
                pojo.setUserName(logs.getUserName());
                pojo.setEntityName(logs.getEntityName());
                pojo.setUserAction(logs.getUserAction());
                response.add(pojo);
            }
            return response;
        }
    }
