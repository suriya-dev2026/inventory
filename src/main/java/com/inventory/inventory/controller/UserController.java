package com.inventory.inventory.controller;

import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.inventory.inventory.messages.UserMessage;
import com.inventory.inventory.model.User;
import com.inventory.inventory.request.UserRequest;
import com.inventory.inventory.response.ApiResponse;
import com.inventory.inventory.response.LoginResponse;
import com.inventory.inventory.service.UserService;
import jakarta.validation.Valid;

@RestController
@RequestMapping(value = "user")
public class UserController {

    @Autowired
	private UserService userService;

	
	@GetMapping("")
	public ResponseEntity<ApiResponse> getAllUsers(){
		try {
			List<User> user = userService.getAllUsers();
			if(user == null || user.isEmpty()) {
				ApiResponse errorResponse = new ApiResponse("error",UserMessage.USER, 404);
				return new ResponseEntity<ApiResponse>(errorResponse,HttpStatus.BAD_REQUEST);
		}
			ApiResponse apiResponse = new ApiResponse("success",UserMessage.LOAD_USERS, 200);
			apiResponse.setData(user);
			return new ResponseEntity<ApiResponse>(apiResponse,HttpStatus.OK);
		}
		catch(Exception e) {
			ApiResponse errorResponse = new ApiResponse("error",e.getMessage(),500);
			return new ResponseEntity<ApiResponse>(errorResponse,HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	@GetMapping("/id/{id}")
	public ResponseEntity<ApiResponse> getUserById(@PathVariable Integer id){
		try {
			User user = userService.getUserById(id);
			if(user == null) {
				ApiResponse errorResponse = new ApiResponse("error",UserMessage.USER, 404);
				return new ResponseEntity<ApiResponse>(errorResponse,HttpStatus.BAD_REQUEST);
			}
			ApiResponse apiResponse = new ApiResponse("success",UserMessage.LOAD_USER, 200);
			apiResponse.setRequestInfo(user);
			return new ResponseEntity<ApiResponse>(apiResponse,HttpStatus.OK);
			}
		catch(Exception e) {
			ApiResponse errorResponse = new ApiResponse("error",e.getMessage(),500);
			return new ResponseEntity<ApiResponse>(errorResponse,HttpStatus.BAD_REQUEST);
		}
	}
	
	@GetMapping("/decending")
	public ResponseEntity<ApiResponse> getUserByAscending(){
		try {
			List<User> user = userService.getAllUsersByDesc();
			if(user == null) {
				ApiResponse errorResponse = new ApiResponse("error",UserMessage.USER, 404);
				return new ResponseEntity<ApiResponse>(errorResponse,HttpStatus.BAD_REQUEST);
			}
			ApiResponse apiResponse = new ApiResponse("success",UserMessage.LOAD_USER, 200);
			apiResponse.setRequestInfo(user);
			return new ResponseEntity<ApiResponse>(apiResponse,HttpStatus.OK);
			}
		catch(Exception e) {
			ApiResponse errorResponse = new ApiResponse("error",e.getMessage(),500);
			return new ResponseEntity<ApiResponse>(errorResponse,HttpStatus.BAD_REQUEST);
		}
	}
	
	@PostMapping("/register")
	public ResponseEntity<ApiResponse> registerUser(@Valid @RequestBody UserRequest userRequest){
		try {
			User user = userService.registerUser(userRequest);
			ApiResponse apiResponse = new ApiResponse("success",UserMessage.ADD_USER, 200);
			apiResponse.setRequestInfo(user);
			return new ResponseEntity<ApiResponse>(apiResponse,HttpStatus.OK);
			}
		catch(Exception e) {
			ApiResponse errorResponse = new ApiResponse("error",e.getMessage(),500);
			return new ResponseEntity<ApiResponse>(errorResponse,HttpStatus.BAD_REQUEST);
		}
	}

	@PostMapping("/login")
	public ResponseEntity<LoginResponse> loginUser(@Valid @RequestBody UserRequest uesrRequest){
		try{
			LoginResponse result = userService.loginUser(uesrRequest);
			return new ResponseEntity<LoginResponse>(result, HttpStatus.OK);
		}
		catch(Exception e){
			LoginResponse errorResponse = new LoginResponse("error", e.getMessage(),500);
			return new ResponseEntity<LoginResponse>(errorResponse,HttpStatus.BAD_REQUEST);
		}
	}

	@PostMapping("/logout")
	public ResponseEntity<LoginResponse> logoutUser(@RequestBody Map<String,String> request){
		try{
			String userName = request.get("userName");		
			LoginResponse result = userService.logout(userName);
			return new ResponseEntity<LoginResponse>(result, HttpStatus.OK);
		}
		catch(Exception e){
			LoginResponse errorResponse = new LoginResponse("error", e.getMessage(),500);
			return new ResponseEntity<LoginResponse>(errorResponse,HttpStatus.BAD_REQUEST);
		}
	}

	@PostMapping("/unlock")
	public ResponseEntity<LoginResponse> unLockUser(@RequestBody UserRequest userRequest){
		try{
			System.out.println("UserName " + userRequest.getUserName());
			LoginResponse result = userService.unLock(userRequest.getUserName());
			return new ResponseEntity<LoginResponse>(result, HttpStatus.OK);
		}
		catch(Exception e){
			LoginResponse errorResponse = new LoginResponse("error", e.getMessage(),500);
			return new ResponseEntity<LoginResponse>(errorResponse,HttpStatus.BAD_REQUEST);
		}
	}

	@PostMapping("/reset")
	public ResponseEntity<LoginResponse> reset(@RequestBody UserRequest userRequest){
		try{
			System.out.println("UserName " + userRequest.getUserName());
			LoginResponse result = userService.reset(userRequest);
			return new ResponseEntity<LoginResponse>(result, HttpStatus.OK);
		}
		catch(Exception e){
			LoginResponse errorResponse = new LoginResponse("error", e.getMessage(),500);
			return new ResponseEntity<LoginResponse>(errorResponse,HttpStatus.BAD_REQUEST);
		}
	}
	@PostMapping("/resets")
	public ResponseEntity<LoginResponse> resets(@RequestBody UserRequest userRequest){
		try{
		
			System.out.println("UserName " + userRequest.getUserName());
			LoginResponse result = userService.resets(userRequest);
			return new ResponseEntity<LoginResponse>(result, HttpStatus.OK);
		}
		catch(Exception e){
			LoginResponse errorResponse = new LoginResponse("error", e.getMessage(),500);
			return new ResponseEntity<LoginResponse>(errorResponse,HttpStatus.BAD_REQUEST);
		}
	}
	
	
	@PutMapping("/update")
	public ResponseEntity<ApiResponse> updateUser(@Valid @RequestBody UserRequest userRequest){
		try {
			User user = userService.updateUser(userRequest);
			if(user == null) {
				ApiResponse errorResponse = new ApiResponse("error",UserMessage.USER, 404);
				return new ResponseEntity<ApiResponse>(errorResponse,HttpStatus.BAD_REQUEST);
			}
			ApiResponse apiResponse = new ApiResponse("success",UserMessage.UPDATE_USER, 200);
			apiResponse.setRequestInfo(user);
			return new ResponseEntity<ApiResponse>(apiResponse,HttpStatus.OK);
			}
		catch(Exception e) {
			ApiResponse errorResponse = new ApiResponse("error",e.getMessage(),500);
			return new ResponseEntity<ApiResponse>(errorResponse,HttpStatus.BAD_REQUEST);
		}
	}
	
	@DeleteMapping("/delete/id/{id}")
	public ResponseEntity<ApiResponse> deleteUser(@PathVariable Integer id){
		try {
			userService.deleteUserById(id);
			ApiResponse apiResponse = new ApiResponse("success",UserMessage.DELETE_USER, 200);
			return new ResponseEntity<ApiResponse>(apiResponse,HttpStatus.OK);
			}
		catch(Exception e) {
			ApiResponse errorResponse = new ApiResponse("error",e.getMessage(),500);
			return new ResponseEntity<ApiResponse>(errorResponse,HttpStatus.BAD_REQUEST);
		}
	}
}
