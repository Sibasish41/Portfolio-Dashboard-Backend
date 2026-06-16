package com.sibasish.portfolio_backend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class AssetHoldingRequest {
    @NotNull
    private Long portfolioId;

    @NotBlank
    private String assetTicker;

    @NotNull
    private BigDecimal quantity;

    @NotNull
    private BigDecimal averageBuyPrice;

    public AssetHoldingRequest() {
    }
}
