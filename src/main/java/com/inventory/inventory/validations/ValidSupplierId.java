package com.inventory.inventory.validations;

import static java.lang.annotation.ElementType.FIELD;
import static java.lang.annotation.ElementType.METHOD;
import static java.lang.annotation.RetentionPolicy.RUNTIME;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;
import com.inventory.inventory.validators.SupplierIdValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

@Constraint(validatedBy = SupplierIdValidator.class)
@Retention(RUNTIME)
@Target({ FIELD, METHOD })
public @interface ValidSupplierId {

    public String message() default "Invalid supplier id";

    public Class<?>[] groups() default {};

    public Class<? extends Payload>[] payload() default {};
}
