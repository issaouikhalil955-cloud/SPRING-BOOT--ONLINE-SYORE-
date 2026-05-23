package com.fsb.onlinestore.web.models.requests;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ProductForm {
    @NotBlank(message = "code is required")
    private String code;
    @NotBlank(message = "Name is required")
    private String name;
    @NotNull(message = "Price is required")
    @DecimalMin(value = "0.01")
    private Double price;
    @NotNull(message = "Quantity is required")
    @Min(1)
    private Integer quantity;
    private String image;

    public class ProductForm {
    @NotNull
    private String code;
    private String name;
    @Min(0)
    private double price;
}
