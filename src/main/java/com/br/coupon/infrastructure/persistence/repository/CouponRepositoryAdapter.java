package com.br.coupon.infrastructure.persistence.repository;

import com.br.coupon.application.port.out.CouponRepositoryPort;
import com.br.coupon.domain.model.Coupon;
import com.br.coupon.infrastructure.persistence.entity.CouponJpaEntity;
import com.br.coupon.adapters.web.mapper.CouponMapper;
import org.springframework.stereotype.Repository;
import java.util.Optional;
import java.util.UUID;

@Repository
public class CouponRepositoryAdapter implements CouponRepositoryPort {

    private final CouponJpaRepository jpaRepository;

    public CouponRepositoryAdapter(CouponJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Coupon save(Coupon coupon) {
        CouponJpaEntity saved = jpaRepository.save(CouponMapper.toEntity(coupon));
        return CouponMapper.toDomain(saved);
    }

    @Override
    public Optional<Coupon> findById(UUID id) {
        return jpaRepository.findById(id)
                .map(CouponMapper::toDomain);
    }
}