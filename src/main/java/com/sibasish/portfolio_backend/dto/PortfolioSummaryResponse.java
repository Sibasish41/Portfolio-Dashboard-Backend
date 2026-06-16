package com.sibasish.portfolio_backend.dto;

import lombok.Getter;

import java.math.BigDecimal;

@Getter
public class PortfolioSummaryResponse {

    private Long portfolioId;
    private String portfolioName;
    private BigDecimal totalInvestment;
    private Integer totalAssets;

    public PortfolioSummaryResponse(
            Long portfolioId,
            String portfolioName,
            BigDecimal totalInvestment,
            Integer totalAssets) {

        this.portfolioId = portfolioId;
        this.portfolioName = portfolioName;
        this.totalInvestment = totalInvestment;
        this.totalAssets = totalAssets;
    }


}
