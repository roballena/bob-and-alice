package com.robby.bobandalice.controller.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductDTO {

    @JsonProperty("id")
    private Long id;

    @JsonProperty("name")
    private String name;
    
    @JsonProperty("price")
    private String price;
    
    public ProductDTO(String name, Double price) {
        this.name = name;
        this.price = String.format("%.2f", price);
    }
}