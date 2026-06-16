package com.sibasish.portfolio_backend.model;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.math.BigDecimal;

@Table("asset_holdings")
@Getter
@Setter
public class AssetHolding {

    @Id
    private Long id;

    private Long portfolioId;

    private String assetTicker;

    private BigDecimal quantity;

    private BigDecimal averageBuyPrice;

    public AssetHolding() {
    }


}
