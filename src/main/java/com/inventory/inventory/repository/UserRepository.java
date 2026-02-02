package com.inventory.inventory.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.inventory.inventory.model.User;

@Repository
public interface UserRepository extends JpaRepository<User ,Integer>{

    boolean existsByIdAndStatus(Integer id ,String status);

    User findByUserName(String userName);

    User findByUserNameAndStatus(String userName,String status);

    User findUserByAccessToken(String accessToken);


    
}
