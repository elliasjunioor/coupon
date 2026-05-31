package com.br.coupon.domain.vo;

import com.br.coupon.domain.exception.InvalidDiscountValueException;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.*;

class DiscountValueTest {

    @Test
    void shouldCreateWhenValueIsGreaterThanMinimum() {
        DiscountValue value = DiscountValue.of(new BigDecimal("1.0"));

        assertThat(value.getValue()).isEqualByComparingTo("1.0");
    }

    @Test
    void shouldCreateWhenValueIsExactlyMinimum() {
        DiscountValue value = DiscountValue.of(new BigDecimal("0.5"));

        assertThat(value.getValue()).isEqualByComparingTo("0.5");
    }

    @Test
    void shouldThrowWhenNull() {
        assertThatThrownBy(() -> DiscountValue.of(null))
                .isInstanceOf(InvalidDiscountValueException.class)
                .hasMessageContaining("discountValue is required");
    }

    @Test
    void shouldThrowWhenLessThanMinimum() {
        assertThatThrownBy(() -> DiscountValue.of(new BigDecimal("0.4")))
                .isInstanceOf(InvalidDiscountValueException.class)
                .hasMessageContaining(">= 0.5");
    }
}
