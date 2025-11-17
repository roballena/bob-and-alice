package com.robby.bobandalice.controller;

import com.robby.bobandalice.core.ProductService;
import com.robby.bobandalice.model.Product;
import jakarta.annotation.ManagedBean;
import jakarta.annotation.PostConstruct;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.Serializable;
import java.util.List;

@Component
@ManagedBean("productBean")
@ViewScoped
@Data
public class ProductBean implements Serializable {

    @Autowired
    private ProductService productService;

    @Autowired
    private LoginBean loginBean;

    private List<Product> products;
    private Product selectedProduct;
    private String productName;
    private String productPrice;
    private boolean editMode = false;
    private Long productIdToDelete;

    @PostConstruct
    public void init() {
        // Check if user is logged in
        if (!loginBean.isLoggedIn()) {
            try {
                FacesContext.getCurrentInstance().getExternalContext()
                    .redirect("login.xhtml");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        loadProducts();
    }

    /**
     * Load all products
     */
    public void loadProducts() {
        products = productService.getAllProducts();
    }

    /**
     * Add new product
     */
    public void addProduct() {
        try {
            productService.addProduct(productName, productPrice);
            clearForm();
            loadProducts();
            FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_INFO,
                    "Success", "Product added successfully"));
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_ERROR,
                    "Error", "Failed to add product"));
        }
    }

    /**
     * Edit product
     */
    public void editProduct(Product product) {
        selectedProduct = product;
        productName = product.getName();
        productPrice = product.getDecryptedPrice();
        editMode = true;
    }

    /**
     * Update product
     */
    public void updateProduct() {
        try {
            productService.updateProduct(selectedProduct.getId(), productName, productPrice);
            loadProducts();
            clearForm();
            FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_INFO,
                    "Success", "Product updated successfully"));
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_ERROR,
                    "Error", "Failed to update product"));
        }
    }

    /**
     * Delete product
     */
    public void deleteProduct(Long productId) {
        try {
            productService.deleteProduct(productId);
            loadProducts();
            FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_INFO,
                    "Success", "Product deleted successfully"));
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_ERROR,
                    "Error", "Failed to delete product"));
        }
    }

    /**
     * Clear form
     */
    public void clearForm() {
        productName = null;
        productPrice = null;
        selectedProduct = null;
        editMode = false;
    }

    /**
     * Cancel edit
     */
    public void cancelEdit() {
        clearForm();
    }
}