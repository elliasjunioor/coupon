package com.br.coupon.adapters.web.mapper;
import com.br.coupon.adapters.web.dto.CouponResponse;
import com.br.coupon.domain.model.Coupon;

public class CouponWebMapper {

    private CouponWebMapper() {
    }

    public static CouponResponse toResponse(Coupon coupon) {
        return new CouponResponse(
                coupon.getId(),
                coupon.getCode().getValue(),
                coupon.getDescription(),
                coupon.getDiscountValue().getValue(),
                coupon.getExpirationDate().getValue(),
                coupon.getStatus(),
                coupon.isPublished(),
                coupon.isRedeemed()
        );
    }
}