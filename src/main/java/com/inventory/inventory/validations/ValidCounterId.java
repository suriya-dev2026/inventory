package com.inventory.inventory.validations;

import com.inventory.inventory.validators.CounterIdValidator;
import static java.lang.annotation.ElementType.FIELD;
import static java.lang.annotation.ElementType.METHOD;
import static java.lang.annotation.RetentionPolicy.RUNTIME;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;


@Constraint(validatedBy = CounterIdValidator.class)
@Retention(RUNTIME)
@Target({ FIELD, METHOD })
public @interface ValidCounterId {

    public String message() default "Invalid counter id";

    public Class<?>[] groups() default {};

    public Class<? extends Payload>[] payload() default {};

}
