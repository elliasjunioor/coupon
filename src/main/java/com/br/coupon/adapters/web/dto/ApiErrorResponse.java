package com.br.coupon.adapters.web.dto;

public record ApiErrorResponse(
        String code,
        String message
) {
}
