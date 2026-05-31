package com.br.coupon.domain.exception;

public class CouponAlreadyDeletedException extends DomainException {

    public CouponAlreadyDeletedException() {
        super("coupon is already deleted.");
    }
}