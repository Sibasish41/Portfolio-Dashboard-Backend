package com.sibasish.portfolio_backend.controller;

import com.sibasish.portfolio_backend.dto.AssetHoldingRequest;
import com.sibasish.portfolio_backend.model.AssetHolding;
import com.sibasish.portfolio_backend.service.AssetHoldingService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/holdings")
public class AssetHoldingController {

    private final AssetHoldingService service;

    public AssetHoldingController(AssetHoldingService assetHoldingService) {
        this.service = assetHoldingService;
    }

    @PostMapping
    public Mono<AssetHolding> createHolding(@Valid @RequestBody AssetHoldingRequest request) {
        return service.createHolding(request);
    }

    @GetMapping
    public Flux<AssetHolding> getAllHoldings() {
        return service.getAllHoldings();
    }

    @GetMapping("/{id}")
    public Mono<AssetHolding> getHoldingById(@PathVariable Long id) {
        return service.getHoldingById(id);
    }

    @GetMapping("/portfolio/{portfolioId}")
    public Flux<AssetHolding>
    getPortfolioHoldings(@PathVariable Long portfolioId) {
        return service.getHoldingsByPortfolioId(portfolioId);
    }
}
