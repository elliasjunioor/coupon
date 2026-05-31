package com.br.coupon.domain.model;

import com.br.coupon.domain.exception.CouponAlreadyDeletedException;
import com.br.coupon.domain.exception.InvalidCouponDescriptionException;
import com.br.coupon.domain.vo.CouponCode;
import com.br.coupon.domain.vo.DiscountValue;
import com.br.coupon.domain.vo.ExpirationDate;
import lombok.Getter;
import lombok.ToString;

import java.time.Clock;
import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@ToString
public class Coupon {

    private final UUID id;

    private final CouponCode code;
    private final String description;
    private final DiscountValue discountValue;
    private final ExpirationDate expirationDate;

    private final boolean published;

    private boolean redeemed;

    private boolean deleted;
    private LocalDateTime deletedAt;

    private Coupon(UUID id,
                   CouponCode code,
                   String description,
                   DiscountValue discountValue,
                   ExpirationDate expirationDate,
                   boolean published) {

        this.id = id;
        this.code = code;
        this.description = description;
        this.discountValue = discountValue;
        this.expirationDate = expirationDate;
        this.published = published;

        this.redeemed = false;

        this.deleted = false;
        this.deletedAt = null;
    }

    public static Coupon create(String rawCode,
                                String description,
                                DiscountValue discountValue,
                                LocalDateTime rawExpirationDate,
                                boolean published,
                                Clock clock) {

        if (description == null || description.isBlank()) {
            throw new InvalidCouponDescriptionException("description is required.");
        }

        CouponCode code = CouponCode.of(rawCode);
        ExpirationDate expirationDate = ExpirationDate.of(rawExpirationDate, clock);

        return new Coupon(
                UUID.randomUUID(),
                code,
                description,
                discountValue,
                expirationDate,
                published
        );
    }

    public void softDelete(Clock clock) {
        if (this.deleted) {
            throw new CouponAlreadyDeletedException();
        }
        this.deleted = true;
        this.deletedAt = LocalDateTime.now(clock);
    }

    public String getStatus() {
        return deleted ? "DELETED" : "ACTIVE";
    }

    public String getCodeValue() {
        return code.getValue();
    }

    public static Coupon reconstruct(UUID id,
                                     CouponCode code,
                                     String description,
                                     DiscountValue discountValue,
                                     ExpirationDate expirationDate,
                                     boolean published,
                                     boolean redeemed,
                                     boolean deleted,
                                     LocalDateTime deletedAt) {

        if (id == null) {
            throw new IllegalArgumentException("id is required.");
        }
        if (code == null) {
            throw new IllegalArgumentException("code is required.");
        }
        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("description is required.");
        }
        if (discountValue == null) {
            throw new IllegalArgumentException("discountValue is required.");
        }
        if (expirationDate == null) {
            throw new IllegalArgumentException("expirationDate is required.");
        }

        Coupon coupon = new Coupon(id, code, description, discountValue, expirationDate, published);
        coupon.redeemed = redeemed;
        coupon.deleted = deleted;
        coupon.deletedAt = deletedAt;

        return coupon;
    }
}
