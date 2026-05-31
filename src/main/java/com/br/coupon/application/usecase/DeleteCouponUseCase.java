package com.br.coupon.application.usecase;

import com.br.coupon.application.port.out.CouponRepositoryPort;
import com.br.coupon.domain.model.Coupon;

import java.time.Clock;
import java.util.UUID;

public class DeleteCouponUseCase {

    private final CouponRepositoryPort repository;
    private final Clock clock;

    public DeleteCouponUseCase(CouponRepositoryPort repository, Clock clock) {
        this.repository = repository;
        this.clock = clock;
    }

    public Coupon execute(UUID id) {
        Coupon coupon = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("coupon not found."));

        coupon.softDelete(clock);

        return repository.save(coupon);
    }
}
