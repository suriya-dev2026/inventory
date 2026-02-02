package com.inventory.inventory.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.inventory.inventory.model.UserLog;



@Repository
public interface UserLogRepository extends JpaRepository<UserLog, Integer>{

    @Query(value ="select count(*) from user_log"
         + " where attempted_user_name = :userName and return_result = 'failure' order by logged_in_time desc limit 3",nativeQuery = true)
    int countLastAttempt(@Param("userName") String userName);

    @Query(value ="select return_result from user_log  order by logged_in_time desc limit 3",nativeQuery = true)
    List<String> lastThreeFailureAttempt(@Param("userName") String userName);

    Optional<UserLog> findTopByAttemptedUserNameAndReturnResultOrderByLoggedInTimeDesc(String userName,String returnResult);


}
