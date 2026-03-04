package com.nexusshop.product_service.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

public class ProductDto {
    private Integer productId;
    private String productTitle;
    private String description;
    private Double price;
    private String imageUrl;
    private String sku;

    private Integer quantity;

    @JsonProperty("category") //  this to change the name of the field in the JSON output to "category" instead of "categoryDto"
    @JsonInclude(JsonInclude.Include.NON_NULL)
    private  CategoryDto categoryDto;
}
