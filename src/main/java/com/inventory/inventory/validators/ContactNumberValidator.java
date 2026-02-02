package com.inventory.inventory.validators;

import com.inventory.inventory.utility.AppUtility;
import com.inventory.inventory.validations.ValidContactNumber;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class ContactNumberValidator implements ConstraintValidator<ValidContactNumber,String>{

    @Override
    public boolean isValid(String contactNumber, ConstraintValidatorContext context) {
       
        return AppUtility.isValidContactNumber(contactNumber);
    }

   

}
