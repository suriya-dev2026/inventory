package com.inventory.inventory.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.inventory.inventory.Dto.ActivityLogDto;
import com.inventory.inventory.model.ActivityLog;

@Repository
public interface ActivityLogRepository extends JpaRepository<ActivityLog, Long>{

    List<ActivityLog> findByEntityName(String entityName);

    @Query(value =" select activity_log.id,activity_log.user_id,user.user_name,activity_log.entity_name,activity_log.user_action, "
                 +" activity_log.existing_value,activity_log.updated_value from activity_log "
                 +" left join user on activity_log.user_id = user.id where user_id = :userId",nativeQuery = true)
    List<ActivityLogDto> getActivityLogById(@Param("userId")Integer userId);

    @Query(value =" select activity_log.id,activity_log.user_id,user.user_name,activity_log.entity_name,activity_log.user_action, "
                 +" activity_log.existing_value,activity_log.updated_value from activity_log "
                 +" left join user on activity_log.user_id = user.id where user_name =:userName",nativeQuery = true)
    List<ActivityLogDto> getActivityLogByUserName(@Param("userName")String userName);

    @Query(value =" select activity_log.id,activity_log.user_id,user.user_name,activity_log.entity_name,"
                 +" activity_log.user_action,activity_log.existing_value,"
                 +" activity_log.updated_value from activity_log "
                 +" left join user on activity_log.user_id = user.id "
                 +" where instr(existing_value,:productName) > 0 ",nativeQuery = true)
    List<ActivityLogDto> findActivityLogByProductName(@Param("productName")String productName);

}
