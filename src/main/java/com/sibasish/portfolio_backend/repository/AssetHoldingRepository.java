package com.sibasish.portfolio_backend.repository;

import com.sibasish.portfolio_backend.model.AssetHolding;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;

public interface AssetHoldingRepository extends ReactiveCrudRepository<AssetHolding, Long> {

    Flux<AssetHolding> findByPortfolioId(Long portfolioId);
}
