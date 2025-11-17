package com.robby.bobandalice.core;

import com.robby.bobandalice.model.Product;
import com.robby.bobandalice.repository.ProductRepository;
import com.robby.bobandalice.util.EncryptionUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    /**
     * Get all products
     */
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    /**
     * Get product by ID
     */
    public Optional<Product> getProductById(Long id) {
        return productRepository.findById(id);
    }

    /**
     * Add a new product
     */
    public Product addProduct(String name, String price) {
        String encryptedPrice = EncryptionUtil.encrypt(price);
        Product product = new Product(name, encryptedPrice);
        return productRepository.save(product);
    }

    /**
     * Update product
     */
    public Product updateProduct(Long id, String name, String price) {
        Product product = getProductById(id)
            .orElseThrow(() -> new IllegalArgumentException("Product not found"));

        product.setName(name);
        product.setEncryptedPrice(EncryptionUtil.encrypt(price));
        return productRepository.save(product);
    }

    /**
     * Delete product
     */
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }
}