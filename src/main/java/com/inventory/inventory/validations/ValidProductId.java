package com.inventory.inventory.validations;

import static java.lang.annotation.ElementType.FIELD;
import static java.lang.annotation.ElementType.METHOD;
import static java.lang.annotation.RetentionPolicy.RUNTIME;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;
import com.inventory.inventory.validators.ProductIdValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

@Constraint(validatedBy = ProductIdValidator.class)
@Retention(RUNTIME)
@Target({ FIELD, METHOD })
public @interface ValidProductId {

    public String message() default "Invalid product id";

    public Class<?>[] groups() default {};

    public Class<? extends Payload>[] payload() default {};
    
}
