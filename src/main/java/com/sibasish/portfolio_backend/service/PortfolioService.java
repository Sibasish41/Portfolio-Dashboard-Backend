package com.sibasish.portfolio_backend.service;

import com.sibasish.portfolio_backend.dto.PortfolioRequest;
import com.sibasish.portfolio_backend.dto.PortfolioSummaryResponse;
import com.sibasish.portfolio_backend.model.AssetHolding;
import com.sibasish.portfolio_backend.model.Portfolio;
import com.sibasish.portfolio_backend.repository.AssetHoldingRepository;
import com.sibasish.portfolio_backend.repository.PortfolioRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;

@Service
public class PortfolioService {

    private final PortfolioRepository portfolioRepository;
    private final AssetHoldingRepository  assetHoldingRepository;

    public PortfolioService(PortfolioRepository portfolioRepository, AssetHoldingRepository assetHoldingRepository) {
        this.portfolioRepository = portfolioRepository;
        this.assetHoldingRepository = assetHoldingRepository;
    }

    public Mono<Portfolio> createPortfolio(PortfolioRequest request){
        Portfolio portfolio = new Portfolio();
        portfolio.setName(request.getName());
        portfolio.setUserId(request.getUserId());
        return portfolioRepository.save(portfolio);
    }

    public Flux<Portfolio> getAllPortfolios(){
        return portfolioRepository.findAll();
    }


    //swichIfEmpty - Fallback to an alternative Mono if this mono is completed without data
    public Mono<Portfolio> getPortfolioById(Long id){
        return portfolioRepository.findById(id)
                .switchIfEmpty(Mono.error(new RuntimeException("Portfolio Not Found")));
    }


    public Flux<Portfolio> getPortfoliosByUserId(Long userId){
        return portfolioRepository.findByUserId(userId);
    }

    //Get Portfolio
    //      ↓
    //Get Holdings
    //      ↓
    //Calculate Summary
    //      ↓
    //Return Response
    public Mono<PortfolioSummaryResponse>  getPortfolioSummary(Long portfolioId){
        return portfolioRepository.findById(portfolioId)
                .switchIfEmpty(Mono.error(new RuntimeException("Portfolio not found")))
                .flatMap(portfolio -> assetHoldingRepository.findByPortfolioId(portfolioId).collectList()
                        .map(assetHoldings -> {
                    BigDecimal totalInvestment = BigDecimal.ZERO;
                    for(AssetHolding holding: assetHoldings){
                        BigDecimal investment =
                                holding.getQuantity()
                                        .multiply(
                                                holding.getAverageBuyPrice()
                                        );
                        totalInvestment =
                                totalInvestment.add(
                                        investment
                                );
                    }

                            return new PortfolioSummaryResponse(
                                    portfolio.getId(),
                                    portfolio.getName(),
                                    totalInvestment,
                                    assetHoldings.size());
                }));
    }
}
