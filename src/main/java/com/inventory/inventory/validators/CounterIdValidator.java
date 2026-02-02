package com.inventory.inventory.validators;

import org.springframework.beans.factory.annotation.Autowired;

import com.inventory.inventory.repository.CounterRepository;
import com.inventory.inventory.validations.ValidCounterId;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class CounterIdValidator implements ConstraintValidator<ValidCounterId,Integer>{

    @Autowired
    private CounterRepository counterRepository;

    @Override
    public boolean isValid(Integer id, ConstraintValidatorContext context) {
       
        return counterRepository.existsByIdAndStatus(id,"active");
    }

}
