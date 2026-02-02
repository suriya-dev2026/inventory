package com.inventory.inventory.validations;

import jakarta.validation.Payload;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;
import com.inventory.inventory.validators.ProductIdValidator;
import jakarta.validation.Constraint;
import static java.lang.annotation.ElementType.FIELD;
import static java.lang.annotation.ElementType.METHOD;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

@Constraint(validatedBy = ProductIdValidator.class)
@Retention(RUNTIME)
@Target({ FIELD, METHOD })
public @interface ValidExistingValue {

    public String message() default "Invalid existing value";

    public Class<?>[] groups() default {};

    public Class<? extends Payload>[] payload() default {};

}
