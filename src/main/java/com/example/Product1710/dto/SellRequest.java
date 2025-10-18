package com.example.Product1710.dto;

import jakarta.validation.constraints.Min;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SellRequest {
    @Min(value = 1, message = "Quantity must be >= 1")
    private int quantity;
}
