package com.wareops.entity;

import javax.persistence.*;

@Entity
@Table(name = "product")
public class Product {
    @Id
    @Column(name = "product_id")
    private int productId;
    
    @Column(name = "sku", unique = true)
    private String sku;
    
    @Column(name = "name", nullable = false)
    private String name;
    
    @Column(name = "category")
    private String category;
    
    @Column(name = "unit_price")
    private double unitPrice;
    
    @Column(name = "reorder_level")
    private int reorderLevel;
    
    @Column(name = "status")
    private String status; // ACTIVE/INACTIVE
    
    // Constructors
    public Product() {}
    
    public Product(int productId, String sku, String name, String category, double unitPrice, int reorderLevel, String status) {
        this.productId = productId;
        this.sku = sku;
        this.name = name;
        this.category = category;
        this.unitPrice = unitPrice;
        this.reorderLevel = reorderLevel;
        this.status = status;
    }
    
    // Getters and Setters
    public int getProductId() { return productId; }
    public void setProductId(int productId) { this.productId = productId; }
    
    public String getSku() { return sku; }
    public void setSku(String sku) { this.sku = sku; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    
    public double getUnitPrice() { return unitPrice; }
    public void setUnitPrice(double unitPrice) { this.unitPrice = unitPrice; }
    
    public int getReorderLevel() { return reorderLevel; }
    public void setReorderLevel(int reorderLevel) { this.reorderLevel = reorderLevel; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    @Override
    public String toString() {
        return "Product [productId=" + productId + ", sku=" + sku + ", name=" + name + 
               ", category=" + category + ", unitPrice=" + unitPrice + 
               ", reorderLevel=" + reorderLevel + ", status=" + status + "]";
    }
}