package com.example.demo.api;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import java.math.BigDecimal;

public record CreateProductRequest(
    @NotBlank String name,
    @DecimalMin(value = "0.01", inclusive = true) BigDecimal price
) {}