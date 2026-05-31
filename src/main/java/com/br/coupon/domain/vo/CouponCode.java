package com.br.coupon.domain.vo;

import com.br.coupon.domain.exception.InvalidCouponCodeException;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

@Getter
@EqualsAndHashCode
@ToString
public final class CouponCode {

    private static final int SIZE = 6;

    private final String value;

    private CouponCode(String value) {
        this.value = value;
    }

    public static CouponCode of(String raw) {
        if (raw == null || raw.isBlank()) {
            throw new InvalidCouponCodeException("code is required.");
        }

        String sanitized = raw.replaceAll("[^A-Za-z0-9]", "");

        if (sanitized.length() != SIZE) {
            throw new InvalidCouponCodeException(
                    "code must have exactly 6 alphanumeric characters after sanitization."
            );
        }

        return new CouponCode(sanitized.toUpperCase());
    }
}
