package com.inventory.inventory.model;

import java.time.LocalDateTime;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import lombok.Data;

@Entity
@Data
@Table(name ="user_log")
public class UserLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Temporal(TemporalType.TIMESTAMP )
    private LocalDateTime loggedInTime;

    @Temporal(TemporalType.TIMESTAMP )
    private LocalDateTime loggedOutTime;

    private String action;

    private String attemptedUserName;

    private String attemptedPassword;

    private String returnResult;

    private String status;

}
