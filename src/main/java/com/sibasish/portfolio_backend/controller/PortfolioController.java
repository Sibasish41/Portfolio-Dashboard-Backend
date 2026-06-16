package com.sibasish.portfolio_backend.controller;

import com.sibasish.portfolio_backend.dto.PortfolioRequest;
import com.sibasish.portfolio_backend.dto.PortfolioSummaryResponse;
import com.sibasish.portfolio_backend.model.Portfolio;
import com.sibasish.portfolio_backend.service.PortfolioService;
import com.sibasish.portfolio_backend.service.UserService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/portfolios")
public class PortfolioController {

    private final PortfolioService portfolioService;

    public PortfolioController(PortfolioService portfolioService) {
        this.portfolioService = portfolioService;
    }

    @PostMapping
    public Mono<Portfolio> createPortfolio(@Valid @RequestBody PortfolioRequest request){
        return portfolioService.createPortfolio(request);
    }

    @GetMapping
    public Flux<Portfolio> getAllPortfolios(){
        return portfolioService.getAllPortfolios();
    }

    @GetMapping("/{id}")
    public Mono<Portfolio> getPortfolioById(@PathVariable Long id){
        return portfolioService.getPortfolioById(id);
    }

    @GetMapping("/users/{userid}/portfolios")
    public Flux<Portfolio> getUserPortfolios(@PathVariable Long userid){
        return portfolioService.getPortfoliosByUserId(userid);
    }

    @GetMapping("/{id}/summary")
    public Mono<PortfolioSummaryResponse> getPortfolioSummary(@PathVariable Long id){
        return portfolioService.getPortfolioSummary(id);
    }
}
