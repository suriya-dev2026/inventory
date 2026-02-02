package com.inventory.inventory.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.inventory.inventory.model.User;
import com.inventory.inventory.repository.UserRepository;
import com.inventory.inventory.request.UserRequest;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    public User getByUserName(UserRequest userRequest){
        return userRepository.findByUserName(userRequest.getUserName());
    }

    public User getUserByUserToken(String accessToken){
        return userRepository.findUserByAccessToken(accessToken);
    }
}
