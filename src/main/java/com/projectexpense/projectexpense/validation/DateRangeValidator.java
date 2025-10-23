package com.projectexpense.projectexpense.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import java.time.LocalDate;

public class DateRangeValidator implements ConstraintValidator<ValidDateRange, LocalDate> {

    private int maxPastDays;
    private int maxFutureDays;

    @Override
    public void initialize(ValidDateRange constraintAnnotation) {
        this.maxPastDays = constraintAnnotation.maxPastDays();
        this.maxFutureDays = constraintAnnotation.maxFutureDays();
    }

    @Override
    public boolean isValid(LocalDate value, ConstraintValidatorContext context) {
        if (value == null) return true; // @NotNull handles nulls separately

        LocalDate now = LocalDate.now();
        LocalDate earliest = now.minusDays(maxPastDays);
        LocalDate latest = now.plusDays(maxFutureDays);

        return !value.isBefore(earliest) && !value.isAfter(latest);
    }
}
