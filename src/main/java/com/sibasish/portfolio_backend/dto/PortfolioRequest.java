package com.sibasish.portfolio_backend.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PortfolioRequest {
    @NotBlank(message = "Portfolio name is required")
    private String name;

    private Long userId;

    public PortfolioRequest() {
    }

}
