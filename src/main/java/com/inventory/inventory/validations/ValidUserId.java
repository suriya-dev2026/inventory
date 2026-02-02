package com.inventory.inventory.validations;

import static java.lang.annotation.ElementType.FIELD;
import static java.lang.annotation.ElementType.METHOD;
import static java.lang.annotation.RetentionPolicy.RUNTIME;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;
import com.inventory.inventory.validators.UserIdValidator;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;


@Constraint(validatedBy = UserIdValidator.class)
@Retention(RUNTIME)
@Target({ FIELD, METHOD })
public @interface ValidUserId {

    public String message() default "Invalid user id";

    public Class<?>[] groups() default {};

    public Class<? extends Payload>[] payload() default {};
}
