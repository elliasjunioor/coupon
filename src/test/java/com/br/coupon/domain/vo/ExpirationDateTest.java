package com.br.coupon.domain.vo;

import com.br.coupon.domain.exception.InvalidExpirationDateException;
import org.junit.jupiter.api.Test;

import java.time.*;

import static org.assertj.core.api.Assertions.*;

class ExpirationDateTest {

    private static Clock fixedClock() {
        return Clock.fixed(Instant.parse("2026-02-17T12:00:00Z"), ZoneOffset.UTC);
    }

    @Test
    void shouldCreateWhenExpirationIsInTheFuture() {
        Clock clock = fixedClock();

        LocalDateTime future = LocalDateTime.ofInstant(
                Instant.parse("2026-02-18T12:00:00Z"),
                ZoneOffset.UTC
        );
        ExpirationDate exp = ExpirationDate.of(future, clock);
        assertThat(exp.getValue()).isEqualTo(future);
    }

    @Test
    void shouldCreateWhenExpirationIsExactlyNow() {
        Clock clock = fixedClock();
        LocalDateTime now = LocalDateTime.ofInstant(
                Instant.parse("2026-02-17T12:00:00Z"),
                ZoneOffset.UTC
        );

        ExpirationDate exp = ExpirationDate.of(now, clock);
        assertThat(exp.getValue()).isEqualTo(now);
    }

    @Test
    void shouldThrowWhenExpirationIsInThePast() {
        Clock clock = fixedClock();
        LocalDateTime past = LocalDateTime.ofInstant(
                Instant.parse("2026-02-16T12:00:00Z"),
                ZoneOffset.UTC
        );

        assertThatThrownBy(() -> ExpirationDate.of(past, clock))
                .isInstanceOf(InvalidExpirationDateException.class)
                .hasMessageContaining("cannot be in the past");
    }

    @Test
    void shouldThrowWhenExpirationIsNull() {
        assertThatThrownBy(() -> ExpirationDate.of(null, fixedClock()))
                .isInstanceOf(InvalidExpirationDateException.class)
                .hasMessageContaining("expirationDate is required");
    }

    @Test
    void shouldThrowWhenClockIsNull() {
        assertThatThrownBy(() -> ExpirationDate.of(LocalDateTime.now(), null))
                .isInstanceOf(InvalidExpirationDateException.class)
                .hasMessageContaining("clock is required");
    }

    @Test
    void shouldReconstructWhenExpirationIsInThePast() {
        LocalDateTime yesterday = LocalDateTime.ofInstant(
                Instant.parse("2026-02-16T12:00:00Z"),
                ZoneOffset.UTC
        );
        ExpirationDate exp = ExpirationDate.reconstruct(yesterday);
        assertThat(exp.getValue()).isEqualTo(yesterday);
    }

    @Test
    void shouldReconstructWhenExpirationIsInTheFuture() {
        LocalDateTime future = LocalDateTime.ofInstant(
                Instant.parse("2026-03-01T12:00:00Z"),
                ZoneOffset.UTC
        );
        ExpirationDate exp = ExpirationDate.reconstruct(future);
        assertThat(exp.getValue()).isEqualTo(future);
    }

    @Test
    void shouldThrowWhenReconstructWithNull() {
        assertThatThrownBy(() -> ExpirationDate.reconstruct(null))
                .isInstanceOf(InvalidExpirationDateException.class)
                .hasMessageContaining("expirationDate is required");
    }
}
