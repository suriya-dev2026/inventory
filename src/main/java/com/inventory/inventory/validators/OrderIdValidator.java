package com.inventory.inventory.validators;

import org.springframework.beans.factory.annotation.Autowired;

import com.inventory.inventory.repository.OrderRepository;
import com.inventory.inventory.validations.ValidOrderId;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class OrderIdValidator implements ConstraintValidator<ValidOrderId,Integer>{

    @Autowired
    private OrderRepository orderRepository;

    @Override
    public boolean isValid(Integer id, ConstraintValidatorContext context) {
        if(id == null){
            return false;
        }
        return orderRepository.existsById(id);
    }
}
