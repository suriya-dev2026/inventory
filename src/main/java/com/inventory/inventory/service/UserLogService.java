package com.inventory.inventory.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import com.inventory.inventory.constants.AppConstants;
import com.inventory.inventory.exceptions.RecordNotFoundException;
import com.inventory.inventory.messages.UserMessage;
import com.inventory.inventory.model.UserLog;
import com.inventory.inventory.repository.UserLogRepository;
import com.inventory.inventory.request.UserRequest;
import com.inventory.inventory.response.LoginResponse;

@Service
public class UserLogService {

    @Autowired
    private UserLogRepository userLogRepository;

    @Autowired
	private BCryptPasswordEncoder bCryptPasswordEncoder;

    public List<UserLog> findAllUserLogs(){
        return userLogRepository.findAll();
    }

    public UserLog findUserLogById(Integer id){
        return userLogRepository.findById(id).orElseThrow(()-> new RecordNotFoundException("user lod" +id+ " is not found"));
    }

    public UserLog addUserLog(UserRequest userRequest,String returnResult){
        UserLog userLog = new UserLog();
        userLog.setLoggedInTime(LocalDateTime.now());
        userLog.setAction("login");
        userLog.setAttemptedUserName(userRequest.getUserName());
        userLog.setAttemptedPassword(bCryptPasswordEncoder.encode(userRequest.getPassword()));
        userLog.setReturnResult(returnResult);  
        if(returnResult == AppConstants.FAILURE){
            userLog.setStatus("inactive");   
        }
        else{
            userLog.setStatus("active");
        }                                                                                                                      
        return userLogRepository.save(userLog);
    }

    public int loginAttempt(String userName){
        return userLogRepository.countLastAttempt(userName);
    }

    public List<String> lastThreeAttempt(String userName){
        return userLogRepository.lastThreeFailureAttempt(userName);
    }

    // public String logout(String token){
    //     Optional<User> userLogOut = userRepository.findByAccessTokenAndStatus(token, "Login");
    //     if(userLogOut.isEmpty()){
    //         return "Invalid token or already logged out";
    //     }
    //     UserLog userLog = userLogOut.get();
    //     userLog.setStatus("Logout");
    //     userLog.setLoggedOutTime(LocalDateTime.now());
    //     userLogRepository.save(userLog);
    //     return "Logout Successfull";
    // }

    public LoginResponse logout(String userName){
	    Optional<UserLog> userLogOut = userLogRepository.findTopByAttemptedUserNameAndReturnResultOrderByLoggedInTimeDesc(userName, "success");
		if(userLogOut.isEmpty()){
			return new LoginResponse("error",UserMessage.INVALID_USER, 401);
		}
		UserLog userLog = userLogOut.get();
		userLog.setStatus("Logout");
		userLog.setLoggedOutTime(LocalDateTime.now());
		userLogRepository.save(userLog);
		return new LoginResponse("success",UserMessage.USER_LOGOUT, 200);
	}

}
