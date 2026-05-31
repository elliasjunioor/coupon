package com.br.coupon.domain.vo;

import com.br.coupon.domain.exception.InvalidExpirationDateException;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

import java.time.Clock;
import java.time.LocalDateTime;

@Getter
@EqualsAndHashCode
@ToString
public final class ExpirationDate {

    private final LocalDateTime value;

    private ExpirationDate(LocalDateTime value) {
        this.value = value;
    }


    public static ExpirationDate of(LocalDateTime raw, Clock clock) {
        if (raw == null) {
            throw new InvalidExpirationDateException("expirationDate is required.");
        }
        if (clock == null) {
            throw new InvalidExpirationDateException("clock is required.");
        }
        if (raw.isBefore(LocalDateTime.now(clock))) {
            throw new InvalidExpirationDateException("expirationDate cannot be in the past.");
        }
        return new ExpirationDate(raw);
    }

    public static ExpirationDate reconstruct(LocalDateTime raw) {
        if (raw == null) {
            throw new InvalidExpirationDateException("expirationDate is required.");
        }
        return new ExpirationDate(raw);
    }
}
