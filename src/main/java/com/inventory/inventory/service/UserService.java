package com.inventory.inventory.service;

import java.util.List;
import java.util.UUID;
import java.util.stream.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import com.inventory.inventory.constants.AppConstants;
import com.inventory.inventory.exceptions.RecordNotFoundException;
import com.inventory.inventory.messages.UserMessage;
import com.inventory.inventory.model.User;
import com.inventory.inventory.repository.UserRepository;
import com.inventory.inventory.request.UserRequest;
import com.inventory.inventory.response.LoginResponse;
import com.inventory.inventory.utility.AppUtility;
import com.inventory.inventory.utility.JwtUtility;

@Service
public class UserService {

    @Autowired
	private UserRepository userRepository;

	@Autowired
	private JwtUtility jwtUtility;

	@Autowired
	private BCryptPasswordEncoder bCryptPasswordEncoder;

	@Autowired
	private UserLogService userLogService;

    public List<User> getAllUsers(){
		return userRepository.findAll();
	}
	
	public User getUserById(Integer id) {
		return userRepository.findById(id).orElseThrow(() -> new RecordNotFoundException("User id "  + id + " is not found"));
	}
	
	public boolean isExistById(Integer id) {
		return userRepository.existsById(id);
	}

    public User registerUser(UserRequest userRequest) {
		System.out.println("user name : " +userRequest.getUserName());
		System.out.println("password: " +userRequest.getPassword());
		User user = new User();
		user.setUserName(userRequest.getUserName());
		user.setPassword(bCryptPasswordEncoder.encode(userRequest.getPassword()));
		return userRepository.save(user);
	}

	public LoginResponse loginUser(UserRequest userRequest)throws Exception {
	 	User user = userRepository.findByUserName(userRequest.getUserName());
		LoginResponse loginResponse;
		if(user == null){
			userLogService.addUserLog(userRequest, AppConstants.FAILURE);
			return new LoginResponse("error", UserMessage.INVALID_USER,401);
		}
		if(!bCryptPasswordEncoder.matches(userRequest.getPassword(),user.getPassword())){
		   userLogService.addUserLog(userRequest, AppConstants.FAILURE);
		// int attemptCount = userLogService.loginAttempt(user.getUserName());
		
		// if(attemptCount == 1){
		// 	return new LoginResponse("error", UserMessage.INVALID_PASSWORD2,403);
		// }
		// if(attemptCount == 2){
		// 	return new LoginResponse("error", UserMessage.INVALID_PASSWORD1,403);
		// }
		// if(attemptCount >= 3){
		// 	return new LoginResponse("error", UserMessage.USER_LOCKED,403);
		// }
			List<String> lastThreeAttempts = userLogService.lastThreeAttempt(user.getUserName()); 
			
			List<String> reversedAttempts = IntStream.rangeClosed(1, lastThreeAttempts.size())
                                 .mapToObj(i -> lastThreeAttempts.get(lastThreeAttempts.size() - i))
                                 .collect(Collectors.toList());
			System.out.println("Last Three attempts " +lastThreeAttempts);
			int index = reversedAttempts.indexOf("success");  // find first "success"
        	if (index != -1) {
            	reversedAttempts = reversedAttempts.subList(index, reversedAttempts.size());  // keep from "success" onwards
        	}  
			System.out.println("Last Three attempts " +reversedAttempts);      
			long attemptCount = AppUtility.countOfStringInArray(reversedAttempts,"failure");
			
			if(attemptCount == 1){
				System.out.println("AttemptCount1 " +attemptCount);
				return new LoginResponse("error", UserMessage.INVALID_PASSWORD2,403);
			}
			if(attemptCount == 2){
				System.out.println("AttemptCount2 " +attemptCount);
				return new LoginResponse("error", UserMessage.INVALID_PASSWORD1,403);
			}
			if(attemptCount >= 3){
				System.out.println("AttemptCount3 " +attemptCount);
				user.setStatus("locked");
				userRepository.save(user);
				return new LoginResponse("error", UserMessage.USER_LOCKED,403);
			}
		}
		else{
			System.out.println("Status" +user.getStatus());
			if(user.getStatus().equals("locked")){
				return new LoginResponse("error", UserMessage.USER_LOCKED,403);
			}
			String accessToken = jwtUtility.generateAccessToken(user);
			user.setAccessToken(accessToken);
			user.setTokenExpiryTime(AppUtility.addTenMinute(30));
			String refreshKey = UUID.randomUUID().toString();
			user.setRefreshKey(refreshKey.replaceAll("-", ""));
			user.setStatus("active");
			userRepository.save(user);
			// String addJsonUser = addJsonUser(addUser);
			// activityLogService.addActivityLog(addUser.getId(), "User", "login", null, addJsonUser);
			userLogService.addUserLog(userRequest, AppConstants.SUCCESS);
			loginResponse = new LoginResponse("success", "user logged in successfully", 200);
			loginResponse.setAccessToken(accessToken);
			loginResponse.setRefreshToken(refreshKey);
			loginResponse.setRequestInfo(user);
			return loginResponse;
		}
		return new LoginResponse("error", UserMessage.INVALID_PASSWORD,403);
	}

	public LoginResponse unLock(String userName){
		User user = userRepository.findByUserName(userName);
		System.out.println("UserName is" +user);
		if(user == null){
			return new LoginResponse("error", UserMessage.INVALID_USER, 200);
		}	
		if(!user.getStatus().equalsIgnoreCase("locked")){
			return new LoginResponse("error", UserMessage.USER_ACTIVE, 200);
		}
		user.setStatus("active");
		userRepository.save(user);
		return new LoginResponse("success", UserMessage.USER_UNLOCK, 200);
	}

	public LoginResponse reset(UserRequest userRequest){
		User user = userRepository.findByUserNameAndStatus(userRequest.getUserName(), "locked");
		if(user == null){
			return new LoginResponse("error",UserMessage.INVALID_USER, 401);
		}
		if(!bCryptPasswordEncoder.matches(userRequest.getPassword(), user.getPassword())){
			return new LoginResponse("error","password mismatch", 200);
		}
		user.setUserName(userRequest.getUserName());
		user.setPassword(bCryptPasswordEncoder.encode(userRequest.getPassword()));
		user.setStatus(AppConstants.ACTIVE);
		userRepository.save(user);
		return new LoginResponse("error",UserMessage.PASSWORD_RESET, 200);
	}

	public LoginResponse resets(UserRequest userRequest){
		User user = userRepository.findByUserNameAndStatus(userRequest.getUserName(), "locked");
		if(user == null){
			return new LoginResponse("error",UserMessage.INVALID_USER, 401);
		}
		// LocalDate today = LocalDate.now(); 
		// Date dbTimestamp = user.getUpdatedAt();
		// LocalDate dbDate = dbTimestamp.toInstant()
        //            .atZone(ZoneId.systemDefault())
        //            .toLocalDate();
		// boolean isToday = LocalDate.now().equals(dbDate);
	
		// Instant instant = date.toInstant();
		// ZonedDateTime zdt = instant.atZone(ZoneId.systemDefault());
		// LocalDate lockedDate = zdt.toLocalDate();
		
		
		// System.out.println("Locked Date .............   " +today);
		// System.out.println("Today.............   " + today);
		if(AppUtility.isToday()){
			return new LoginResponse("success","please try after one day", 401);
		}
			user.setUserName(userRequest.getUserName());
			user.setPassword(bCryptPasswordEncoder.encode(userRequest.getPassword()));
			user.setStatus(AppConstants.ACTIVE);
			userRepository.save(user);
		return new LoginResponse("success",UserMessage.PASSWORD_RESET, 200);
	}

	public User updateUser(UserRequest userRequest) {
		User user = userRepository.findById(userRequest.getId()).orElseThrow(() -> new RecordNotFoundException("User id "  + userRequest.getId() + " is not found"));
		user.setUserName(userRequest.getUserName());
		user.setPassword(userRequest.getPassword());
		return userRepository.save(user);
	}

    public User deleteUserById(Integer id) {
		User user = userRepository.findById(id).orElseThrow(() -> new RecordNotFoundException("User id "  + id + " is not found"));
		user.setStatus(AppConstants.INACTIVE);
		return userRepository.save(user);
	}

	public List<User> getAllUsersByDesc(){
		return userRepository.findAll(Sort.by("userName").descending());
		// Sort sort = Sort.by(
		// Sort.Order.asc("userName"));
		// return userRepository.findAll(sort);
	}
	public LoginResponse logout(String userName){
	    // Optional<UserLog> userLogOut = userLogRepository.findTopByAttemptedUserNameAndReturnResultOrderByLoggedInTimeDesc(userName, "success");
		User user = userRepository.findByUserName(userName);
		if(user == null){
			return new LoginResponse("error",UserMessage.INVALID_USER, 401);
		}
		user.setStatus("loggedout");
		userRepository.save(user);
		return new LoginResponse("success",UserMessage.USER_LOGOUT, 200);
	}

	// private String addJsonUser(User addUser){
    //      return "{"
    //         + "\"Id\":\"" + addUser.getId()+ "\","
    //         + "\"userName\":\"" + addUser.getUserName() + "\","
    //         + "\"password\":\"" + addUser.getPassword() + "\","
	// 		+ "\"accessToken\":\"" + addUser.getAccessToken() + "\","
    //         + "\"tokenExpiryTime\":\"" + addUser.getTokenExpiryTime() + "\","
	// 		 + "\"refreshKey\":\"" + addUser.getRefreshKey() + "\""
    //         + "}";
	// }
}
