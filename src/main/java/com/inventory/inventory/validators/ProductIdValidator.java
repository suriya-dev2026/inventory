package com.inventory.inventory.validators;

import org.springframework.beans.factory.annotation.Autowired;

import com.inventory.inventory.repository.ProductRepository;
import com.inventory.inventory.validations.ValidProductId;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class ProductIdValidator implements ConstraintValidator<ValidProductId,Integer>{

    @Autowired
    private ProductRepository productRepository;

    @Override
    public boolean isValid(Integer id, ConstraintValidatorContext context) {
        if(id == null){
            return false;
        }
       return productRepository.existsById(id);
    }

}
