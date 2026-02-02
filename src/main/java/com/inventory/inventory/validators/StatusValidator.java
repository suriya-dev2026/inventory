package com.inventory.inventory.validators;

import com.inventory.inventory.validations.ValidStatus;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class StatusValidator implements ConstraintValidator<ValidStatus,String>{

    @Override
    public boolean isValid(String status, ConstraintValidatorContext context) {
        if(status.equalsIgnoreCase("active") || status.equalsIgnoreCase("inactive"))
            return true;
        else
            return false;
    }
}
