package com.example.orders;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
public record OrderRequest(@NotBlank @Size(max=200) String product, @Min(1) int quantity,
                           @NotNull @DecimalMin("0.01") @Digits(integer=10,fraction=2) BigDecimal unitPrice) {}
