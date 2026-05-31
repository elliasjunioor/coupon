package com.br.coupon.application.usecase;

import com.br.coupon.application.port.out.CouponRepositoryPort;
import com.br.coupon.domain.model.Coupon;
import com.br.coupon.domain.vo.DiscountValue;

import java.math.BigDecimal;
import java.time.Clock;
import java.time.LocalDateTime;

public class CreateCouponUseCase {

    private final CouponRepositoryPort repository;
    private final Clock clock;

    public CreateCouponUseCase(CouponRepositoryPort repository, Clock clock) {
        this.repository = repository;
        this.clock = clock;
    }

    public Coupon execute(String code,
                          String description,
                          BigDecimal discountValue,
                          LocalDateTime expirationDate,
                          boolean published) {

        Coupon coupon = Coupon.create(
                code,
                description,
                DiscountValue.of(discountValue),
                expirationDate,
                published,
                clock
        );

        return repository.save(coupon);
    }
}
