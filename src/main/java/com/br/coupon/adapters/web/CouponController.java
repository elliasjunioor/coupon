package com.br.coupon.adapters.web;

import com.br.coupon.adapters.web.dto.CouponResponse;
import com.br.coupon.adapters.web.dto.CreateCouponRequest;
import com.br.coupon.application.usecase.CreateCouponUseCase;
import com.br.coupon.application.usecase.DeleteCouponUseCase;
import com.br.coupon.application.usecase.GetCouponByIdUseCase;
import com.br.coupon.domain.model.Coupon;
import com.br.coupon.adapters.web.mapper.CouponWebMapper;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/coupon")
public class CouponController {

    private final CreateCouponUseCase createCouponUseCase;
    private final DeleteCouponUseCase deleteCouponUseCase;
    private final GetCouponByIdUseCase getCouponByIdUseCase;

    public CouponController(CreateCouponUseCase createCouponUseCase,
                            DeleteCouponUseCase deleteCouponUseCase,
                            GetCouponByIdUseCase getCouponByIdUseCase) {
        this.createCouponUseCase = createCouponUseCase;
        this.deleteCouponUseCase = deleteCouponUseCase;
        this.getCouponByIdUseCase = getCouponByIdUseCase;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CouponResponse create(@Valid @RequestBody CreateCouponRequest request) {
        Coupon created = createCouponUseCase.execute(
                request.code(),
                request.description(),
                request.discountValue(),
                request.expirationDate(),
                request.published()
        );
        return CouponWebMapper.toResponse(created);
    }

    @GetMapping("/{id}")
    public CouponResponse getById(@PathVariable UUID id) {
        Coupon coupon = getCouponByIdUseCase.execute(id);
        return CouponWebMapper.toResponse(coupon);
    }

    @DeleteMapping("/{id}")
    public CouponResponse delete(@PathVariable UUID id) {
        Coupon deleted = deleteCouponUseCase.execute(id);
        return CouponWebMapper.toResponse(deleted);
    }
}
