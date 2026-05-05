package com.fintech.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Target({ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = MultipleOfTenThousandValidator.class)
@Documented
public @interface MultipleOfTenThousand {

    String message() default "Số tiền giao dịch phải là bội số của 10.000 VNĐ";

    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}