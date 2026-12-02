package com.bookstore.product.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record UpdatePriceRequest(
    @NotNull @Positive BigDecimal price
) {

}
