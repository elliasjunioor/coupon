package com.br.coupon.infrastructure.config;

import com.br.coupon.application.port.out.CouponRepositoryPort;
import com.br.coupon.application.usecase.CreateCouponUseCase;
import com.br.coupon.application.usecase.DeleteCouponUseCase;
import com.br.coupon.application.usecase.GetCouponByIdUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Clock;

@Configuration
public class UseCaseConfig {

    @Bean
    public CreateCouponUseCase createCouponUseCase(CouponRepositoryPort repositoryPort, Clock clock) {
        return new CreateCouponUseCase(repositoryPort, clock);
    }

    @Bean
    public DeleteCouponUseCase deleteCouponUseCase(CouponRepositoryPort repositoryPort, Clock clock) {
        return new DeleteCouponUseCase(repositoryPort, clock);
    }

    @Bean
    public GetCouponByIdUseCase getCouponByIdUseCase(CouponRepositoryPort repositoryPort) {
        return new GetCouponByIdUseCase(repositoryPort);
    }
}
