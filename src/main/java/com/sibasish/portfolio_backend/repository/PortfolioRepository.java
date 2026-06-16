package com.sibasish.portfolio_backend.repository;

import com.sibasish.portfolio_backend.model.Portfolio;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;

public interface PortfolioRepository extends ReactiveCrudRepository<Portfolio, Long> {

    Flux<Portfolio> findByUserId(Long userId); //Derived Query Method
}
