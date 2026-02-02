package com.inventory.inventory.validations;

import static java.lang.annotation.ElementType.FIELD;
import static java.lang.annotation.ElementType.METHOD;
import static java.lang.annotation.RetentionPolicy.RUNTIME;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;
import com.inventory.inventory.validators.SalesTypeValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

@Constraint(validatedBy = SalesTypeValidator.class)
@Retention(RUNTIME)
@Target({ FIELD, METHOD })
public @interface ValidSalesType {

    public String message() default "Invalid category id";

    public Class<?>[] groups() default {};

    public Class<? extends Payload>[] payload() default {};

}
