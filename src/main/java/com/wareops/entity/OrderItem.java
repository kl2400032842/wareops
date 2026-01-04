package com.wareops.entity;

import javax.persistence.*;

@Entity
@Table(name = "order_item")
public class OrderItem {
    @Id
    @Column(name = "order_item_id")
    private int orderItemId;
    
    @Column(name = "order_id")
    private int orderId;
    
    @Column(name = "product_id")
    private int productId;
    
    @Column(name = "qty")
    private int qty;
    
    @Column(name = "selling_price")
    private double sellingPrice;
    
    // Constructors
    public OrderItem() {}
    
    public OrderItem(int orderItemId, int orderId, int productId, int qty, double sellingPrice) {
        this.orderItemId = orderItemId;
        this.orderId = orderId;
        this.productId = productId;
        this.qty = qty;
        this.sellingPrice = sellingPrice;
    }
    
    // Getters and Setters
    public int getOrderItemId() { return orderItemId; }
    public void setOrderItemId(int orderItemId) { this.orderItemId = orderItemId; }
    
    public int getOrderId() { return orderId; }
    public void setOrderId(int orderId) { this.orderId = orderId; }
    
    public int getProductId() { return productId; }
    public void setProductId(int productId) { this.productId = productId; }
    
    public int getQty() { return qty; }
    public void setQty(int qty) { this.qty = qty; }
    
    public double getSellingPrice() { return sellingPrice; }
    public void setSellingPrice(double sellingPrice) { this.sellingPrice = sellingPrice; }
    
    @Override
    public String toString() {
        return "OrderItem [orderItemId=" + orderItemId + ", orderId=" + orderId + 
               ", productId=" + productId + ", qty=" + qty + 
               ", sellingPrice=" + sellingPrice + "]";
    }
}