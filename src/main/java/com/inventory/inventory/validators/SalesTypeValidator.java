package com.inventory.inventory.validators;

import com.inventory.inventory.validations.ValidSalesType;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class SalesTypeValidator implements ConstraintValidator<ValidSalesType,String>{

    @Override
    public boolean isValid(String salesType, ConstraintValidatorContext context) {
        if(salesType.equalsIgnoreCase("online") || (salesType.equalsIgnoreCase("offline"))){
            return true;
        }
        else
        {
            return false;
        }
    }

}
