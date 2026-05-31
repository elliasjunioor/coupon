package com.br.coupon.domain.model;

import com.br.coupon.domain.exception.CouponAlreadyDeletedException;
import com.br.coupon.domain.exception.InvalidCouponDescriptionException;
import com.br.coupon.domain.vo.DiscountValue;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.*;

import static org.assertj.core.api.Assertions.*;

class CouponTest {

    private static Clock fixedClock() {
        return Clock.fixed(Instant.parse("2026-02-17T12:00:00Z"), ZoneOffset.UTC);
    }

    @Test
    void shouldCreateCouponAsPublishedWhenFlagIsTrue() {
        Clock clock = fixedClock();

        Coupon coupon = Coupon.create(
                "AB-C123",
                "Black Friday",
                DiscountValue.of(new BigDecimal("0.8")),
                LocalDateTime.ofInstant(Instant.parse("2026-03-01T12:00:00Z"), ZoneOffset.UTC),
                true,
                clock
        );

        assertThat(coupon.isPublished()).isTrue();
        assertThat(coupon.getCode().getValue()).isEqualTo("ABC123");
        assertThat(coupon.getStatus()).isEqualTo("ACTIVE");
        assertThat(coupon.isDeleted()).isFalse();
        assertThat(coupon.getDeletedAt()).isNull();
    }

    @Test
    void shouldSoftDeleteCoupon() {
        Clock clock = fixedClock();

        Coupon coupon = Coupon.create(
                "ABC-123",
                "Promo",
                DiscountValue.of(new BigDecimal("1.0")),
                LocalDateTime.ofInstant(Instant.parse("2026-03-01T12:00:00Z"), ZoneOffset.UTC),
                false,
                clock
        );

        coupon.softDelete(clock);

        assertThat(coupon.isDeleted()).isTrue();
        assertThat(coupon.getDeletedAt()).isNotNull();
        assertThat(coupon.getStatus()).isEqualTo("DELETED");
    }

    @Test
    void shouldNotAllowDeletingAlreadyDeletedCoupon() {
        Clock clock = fixedClock();

        Coupon coupon = Coupon.create(
                "ABC123",
                "Promo",
                DiscountValue.of(new BigDecimal("1.0")),
                LocalDateTime.ofInstant(Instant.parse("2026-03-01T12:00:00Z"), ZoneOffset.UTC),
                false,
                clock
        );

        coupon.softDelete(clock);

        assertThatThrownBy(() -> coupon.softDelete(clock))
                .isInstanceOf(CouponAlreadyDeletedException.class)
                .hasMessageContaining("already deleted");
    }

    @Test
    void shouldThrowWhenDescriptionIsBlank() {
        Clock clock = fixedClock();

        assertThatThrownBy(() -> Coupon.create(
                "ABC123",
                "   ",
                DiscountValue.of(new BigDecimal("1.0")),
                LocalDateTime.ofInstant(Instant.parse("2026-03-01T12:00:00Z"), ZoneOffset.UTC),
                false,
                clock
        ))
                .isInstanceOf(InvalidCouponDescriptionException.class)
                .hasMessageContaining("description is required");
    }
}
