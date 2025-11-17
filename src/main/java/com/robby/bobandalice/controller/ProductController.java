package com.robby.bobandalice.controller;

import com.robby.bobandalice.controller.dto.ProductDTO;
import com.robby.bobandalice.core.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private static final String API_KEY_HEADER = "X-API-Key";

    private final ProductService productService;

    @GetMapping
    public List<ProductDTO> getAllProducts() {
        return productService.getAllProducts()
            .stream()
            .map(product -> new ProductDTO(
                product.getId(),
                product.getName(),
                product.getDecryptedPrice()
            ))
            .toList();
    }

    @GetMapping("{id}")
    public ResponseEntity<ProductDTO> getProduct(
        @PathVariable Long id
    ) {
        return productService.getProductById(id)
            .map(p -> ResponseEntity.ok(
                new ProductDTO(
                    p.getId(),
                    p.getName(),
                    p.getDecryptedPrice()
                )
            )).orElseGet(
                () -> ResponseEntity.notFound().build()
            );
    }
}
