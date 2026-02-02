package com.inventory.inventory.validators;

import org.springframework.beans.factory.annotation.Autowired;

import com.inventory.inventory.repository.SupplierRepository;
import com.inventory.inventory.validations.ValidSupplierId;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class SupplierIdValidator implements ConstraintValidator<ValidSupplierId,Integer>{

    @Autowired
    private SupplierRepository supplierRepository;

    @Override
    public boolean isValid(Integer id, ConstraintValidatorContext context) {
        if(id == null){
            return false;
        }
      return supplierRepository.existsByIdAndStatus(id,"active");
    }

}
