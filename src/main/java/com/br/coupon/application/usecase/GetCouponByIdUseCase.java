package com.br.coupon.application.usecase;

import com.br.coupon.application.port.out.CouponRepositoryPort;
import com.br.coupon.domain.model.Coupon;

import java.util.UUID;

public class GetCouponByIdUseCase {

    private final CouponRepositoryPort repository;

    public GetCouponByIdUseCase(CouponRepositoryPort repository) {
        this.repository = repository;
    }

    public Coupon execute(UUID id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("coupon not found."));
    }
}
