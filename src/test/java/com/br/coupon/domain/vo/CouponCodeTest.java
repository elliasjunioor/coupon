package com.br.coupon.domain.vo;

import com.br.coupon.domain.exception.InvalidCouponCodeException;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class CouponCodeTest {

    @Test
    void shouldRemoveSpecialCharactersAndKeepSixChars() {
        CouponCode code = CouponCode.of("AB-C_1@2#3");
        assertThat(code.getValue()).isEqualTo("ABC123");
    }

    @Test
    void shouldUppercaseCode() {
        CouponCode code = CouponCode.of("ab-c123");
        assertThat(code.getValue()).isEqualTo("ABC123");
    }

    @Test
    void shouldThrowWhenNull() {
        assertThatThrownBy(() -> CouponCode.of(null))
                .isInstanceOf(InvalidCouponCodeException.class)
                .hasMessageContaining("code is required");
    }

    @Test
    void shouldThrowWhenBlank() {
        assertThatThrownBy(() -> CouponCode.of("   "))
                .isInstanceOf(InvalidCouponCodeException.class)
                .hasMessageContaining("code is required");
    }

    @Test
    void shouldThrowWhenSanitizedIsNotSixChars() {
        assertThatThrownBy(() -> CouponCode.of("A-B"))
                .isInstanceOf(InvalidCouponCodeException.class)
                .hasMessageContaining("exactly 6");
    }
}
