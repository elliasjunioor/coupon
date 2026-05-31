package com.br.coupon.application.usecase;

import com.br.coupon.application.port.out.CouponRepositoryPort;
import com.br.coupon.domain.model.Coupon;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.math.BigDecimal;
import java.time.*;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class CreateCouponUseCaseTest {

    private static Clock fixedClock() {
        return Clock.fixed(Instant.parse("2026-02-17T12:00:00Z"), ZoneOffset.UTC);
    }

    @Test
    void shouldCreateAndSaveCoupon() {
        CouponRepositoryPort repository = mock(CouponRepositoryPort.class);
        Clock clock = fixedClock();

        when(repository.save(any(Coupon.class))).thenAnswer(invocation -> invocation.getArgument(0));

        CreateCouponUseCase useCase = new CreateCouponUseCase(repository, clock);

        LocalDateTime expiration = LocalDateTime.ofInstant(
                Instant.parse("2026-03-01T12:00:00Z"),
                ZoneOffset.UTC
        );

        Coupon result = useCase.execute(
                "AB-C123",
                "Promo",
                new BigDecimal("0.8"),
                expiration,
                true
        );

        ArgumentCaptor<Coupon> captor = ArgumentCaptor.forClass(Coupon.class);
        verify(repository, times(1)).save(captor.capture());

        Coupon saved = captor.getValue();

        assertThat(saved.getCode().getValue()).isEqualTo("ABC123");
        assertThat(saved.getDescription()).isEqualTo("Promo");
        assertThat(saved.isPublished()).isTrue();
        assertThat(saved.getStatus()).isEqualTo("ACTIVE");
        assertThat(result).isSameAs(saved);
    }
}
