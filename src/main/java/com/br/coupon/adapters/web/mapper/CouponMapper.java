package com.br.coupon.adapters.web.mapper;

import com.br.coupon.domain.model.Coupon;
import com.br.coupon.domain.vo.CouponCode;
import com.br.coupon.domain.vo.DiscountValue;
import com.br.coupon.domain.vo.ExpirationDate;
import com.br.coupon.infrastructure.persistence.entity.CouponJpaEntity;

public class CouponMapper {

    private CouponMapper() {
    }

    public static CouponJpaEntity toEntity(Coupon coupon) {
        CouponJpaEntity entity = new CouponJpaEntity();

        entity.setId(coupon.getId());
        entity.setCode(coupon.getCodeValue());
        entity.setDescription(coupon.getDescription());
        entity.setDiscountValue(coupon.getDiscountValue().getValue());
        entity.setExpirationDate(coupon.getExpirationDate().getValue());
        entity.setPublished(coupon.isPublished());
        entity.setRedeemed(coupon.isRedeemed());
        entity.setDeleted(coupon.isDeleted());
        entity.setDeletedAt(coupon.getDeletedAt());

        return entity;
    }

    public static Coupon toDomain(CouponJpaEntity entity) {
        return Coupon.reconstruct(
                entity.getId(),
                CouponCode.of(entity.getCode()),
                entity.getDescription(),
                DiscountValue.of(entity.getDiscountValue()),
                ExpirationDate.reconstruct(entity.getExpirationDate()),
                entity.isPublished(),
                entity.isRedeemed(),
                entity.isDeleted(),
                entity.getDeletedAt()
        );
    }
}
