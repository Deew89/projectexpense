package com.projectexpense.projectexpense.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = DateRangeValidator.class)
@Target({ ElementType.FIELD })
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidDateRange {

    String message() default "Date must not be too far in the past or future";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};

    int maxPastDays() default 365; // 1 year
    int maxFutureDays() default 30; // 1 month
}
