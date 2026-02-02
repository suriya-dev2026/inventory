package com.inventory.inventory.validators;

import org.springframework.beans.factory.annotation.Autowired;
import com.inventory.inventory.repository.UserRepository;
import com.inventory.inventory.validations.ValidUserId;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class UserIdValidator implements ConstraintValidator<ValidUserId,Integer>{

    @Autowired
    private UserRepository userRepository;
    @Override
    public boolean isValid(Integer id, ConstraintValidatorContext context) {
        if(id == null){
            return false;
        }
        return userRepository.existsByIdAndStatus(id,"active");
    }

}
