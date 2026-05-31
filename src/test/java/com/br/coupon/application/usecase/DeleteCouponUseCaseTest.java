package com.br.coupon.application.usecase;

import com.br.coupon.application.port.out.CouponRepositoryPort;
import com.br.coupon.domain.model.Coupon;
import com.br.coupon.domain.vo.DiscountValue;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.*;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class DeleteCouponUseCaseTest {

    private static Clock fixedClock() {
        return Clock.fixed(Instant.parse("2026-02-17T12:00:00Z"), ZoneOffset.UTC);
    }

    @Test
    void shouldSoftDeleteAndSaveCoupon() {
        CouponRepositoryPort repository = mock(CouponRepositoryPort.class);
        Clock clock = fixedClock();

        UUID id = UUID.randomUUID();

        Coupon existing = Coupon.reconstruct(
                id,
                com.br.coupon.domain.vo.CouponCode.of("ABC123"),
                "Promo",
                DiscountValue.of(new BigDecimal("1.0")),
                com.br.coupon.domain.vo.ExpirationDate.of(
                        LocalDateTime.ofInstant(Instant.parse("2026-03-01T12:00:00Z"), ZoneOffset.UTC),
                        clock
                ),
                false,
                false,
                false,
                null
        );

        when(repository.findById(id)).thenReturn(Optional.of(existing));
        when(repository.save(any(Coupon.class))).thenAnswer(invocation -> invocation.getArgument(0));

        DeleteCouponUseCase useCase = new DeleteCouponUseCase(repository, clock);

        Coupon result = useCase.execute(id);

        verify(repository, times(1)).findById(id);
        verify(repository, times(1)).save(existing);

        assertThat(result.isDeleted()).isTrue();
        assertThat(result.getStatus()).isEqualTo("DELETED");
        assertThat(result.getDeletedAt()).isNotNull();
    }

    @Test
    void shouldThrowWhenCouponNotFound() {
        CouponRepositoryPort repository = mock(CouponRepositoryPort.class);
        Clock clock = fixedClock();

        UUID id = UUID.randomUUID();

        when(repository.findById(id)).thenReturn(Optional.empty());

        DeleteCouponUseCase useCase = new DeleteCouponUseCase(repository, clock);

        assertThatThrownBy(() -> useCase.execute(id))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("coupon not found");

        verify(repository, times(1)).findById(id);
        verify(repository, never()).save(any());
    }
}
