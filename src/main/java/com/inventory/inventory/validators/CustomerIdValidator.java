package com.inventory.inventory.validators;

import org.springframework.beans.factory.annotation.Autowired;

import com.inventory.inventory.repository.CustomerRepository;
import com.inventory.inventory.validations.ValidCustomerId;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class CustomerIdValidator implements ConstraintValidator<ValidCustomerId,Integer>{

    @Autowired
    private CustomerRepository customerRepository;

    @Override
    public boolean isValid(Integer id, ConstraintValidatorContext context) {
        return customerRepository.existsById(id);
    }

}
