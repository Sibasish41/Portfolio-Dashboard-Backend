package com.sibasish.portfolio_backend.service;

import com.sibasish.portfolio_backend.dto.AssetHoldingRequest;
import com.sibasish.portfolio_backend.model.AssetHolding;
import com.sibasish.portfolio_backend.repository.AssetHoldingRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class AssetHoldingService {

    private final AssetHoldingRepository repository;

    public AssetHoldingService(AssetHoldingRepository repository) {
        this.repository = repository;
    }

    public Mono<AssetHolding> createHolding(AssetHoldingRequest request){
        AssetHolding holding = new AssetHolding();
        holding.setPortfolioId(request.getPortfolioId());
        holding.setAssetTicker(request.getAssetTicker());
        holding.setQuantity(request.getQuantity());
        holding.setAverageBuyPrice(request.getAverageBuyPrice());
        return repository.save(holding);
    }

    public Flux<AssetHolding> getAllHoldings() {
        return repository.findAll();
    }

    public Mono<AssetHolding> getHoldingById(Long id) {
        return repository.findById(id)
                .switchIfEmpty(Mono.error(new RuntimeException("Asset Holding not found!")));
    }

    public Flux<AssetHolding> getHoldingsByPortfolioId(Long portfolioId) {
        return repository.findByPortfolioId(portfolioId);
    }

}
