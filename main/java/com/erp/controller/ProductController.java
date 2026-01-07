package com.erp.controller;

import com.erp.dao.ProductDAO;
import com.erp.model.Product;
import java.sql.SQLException;
import java.util.List;

public class ProductController {
    private ProductDAO productDAO;
    
    public ProductController() {
        this.productDAO = new ProductDAO();
    }
    
    public void addProduct(String name, String category, double price, int quantity) {
        try {
            Product product = new Product(name, category, price, quantity);
            productDAO.createProduct(product);
            System.out.println("Product added successfully!");
        } catch (SQLException e) {
            System.out.println("Error adding product: " + e.getMessage());
        }
    }
    
    public void viewAllProducts() {
        try {
            List<Product> products = productDAO.getAllProducts();
            if (products.isEmpty()) {
                System.out.println("No products found.");
            } else {
                System.out.println("\n=== PRODUCTS ===");
                for (Product product : products) {
                    System.out.println(product);
                }
            }
        } catch (SQLException e) {
            System.out.println("Error retrieving products: " + e.getMessage());
        }
    }
    
    public void updateProduct(int id, String name, String category, double price, int quantity) {
        try {
            Product product = new Product(name, category, price, quantity);
            product.setId(id);
            productDAO.updateProduct(product);
            System.out.println("Product updated successfully!");
        } catch (SQLException e) {
            System.out.println("Error updating product: " + e.getMessage());
        }
    }
    
    public void deleteProduct(int id) {
        try {
            productDAO.deleteProduct(id);
            System.out.println("Product deleted successfully!");
        } catch (SQLException e) {
            System.out.println("Error deleting product: " + e.getMessage());
        }
    }
}