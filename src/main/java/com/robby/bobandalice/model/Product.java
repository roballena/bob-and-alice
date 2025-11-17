package com.robby.bobandalice.model;

import com.robby.bobandalice.util.EncryptionUtil;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "products")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Product {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String name;
    
    @Column(nullable = false)
    private String encryptedPrice; // AES-256 encrypted price
    
    public Product(String name, String encryptedPrice) {
        this.name = name;
        this.encryptedPrice = encryptedPrice;
    }

    public String getDecryptedPrice() {
        return EncryptionUtil.decrypt(encryptedPrice);
    }
}