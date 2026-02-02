package com.inventory.inventory.validators;

import org.springframework.beans.factory.annotation.Autowired;
import com.inventory.inventory.repository.CategoryRepository;
import com.inventory.inventory.validations.ValidCategoryId;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class CategoryIdValidator implements ConstraintValidator<ValidCategoryId,Integer>{

    @Autowired
    private CategoryRepository categoryRepository;

    @Override
    public boolean isValid(Integer id, ConstraintValidatorContext context) {
        return categoryRepository.existsByIdAndStatus(id,"active");
    }

}
