package com.securityparking.api.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = PastOrPresentTimestampValidator.class)
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface PastOrPresentTimestamp {
    String message() default "Data não pode ser futura";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}