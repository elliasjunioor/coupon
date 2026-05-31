package com.br.coupon.domain.vo;

import com.br.coupon.domain.exception.InvalidDiscountValueException;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

import java.math.BigDecimal;

@Getter
@EqualsAndHashCode
@ToString
public final class DiscountValue {

    private static final BigDecimal MIN = new BigDecimal("0.5");

    private final BigDecimal value;

    private DiscountValue(BigDecimal value) {
        this.value = value;
    }

    public static DiscountValue of(BigDecimal raw) {
        if (raw == null) {
            throw new InvalidDiscountValueException("discountValue is required.");
        }

        if (raw.compareTo(MIN) < 0) {
            throw new InvalidDiscountValueException("discountValue must be >= 0.5.");
        }

        return new DiscountValue(raw);
    }
}
