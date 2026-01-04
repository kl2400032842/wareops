package com.wareops.entity;

import javax.persistence.*;

@Entity
@Table(name = "purchase_item")
public class PurchaseItem {
    @Id
    @Column(name = "purchase_item_id")
    private int purchaseItemId;
    
    @Column(name = "receipt_id")
    private int receiptId;
    
    @Column(name = "product_id")
    private int productId;
    
    @Column(name = "qty")
    private int qty;
    
    @Column(name = "unit_cost")
    private double unitCost;
    
    // Constructors
    public PurchaseItem() {}
    
    public PurchaseItem(int purchaseItemId, int receiptId, int productId, int qty, double unitCost) {
        this.purchaseItemId = purchaseItemId;
        this.receiptId = receiptId;
        this.productId = productId;
        this.qty = qty;
        this.unitCost = unitCost;
    }
    
    // Getters and Setters
    public int getPurchaseItemId() { return purchaseItemId; }
    public void setPurchaseItemId(int purchaseItemId) { this.purchaseItemId = purchaseItemId; }
    
    public int getReceiptId() { return receiptId; }
    public void setReceiptId(int receiptId) { this.receiptId = receiptId; }
    
    public int getProductId() { return productId; }
    public void setProductId(int productId) { this.productId = productId; }
    
    public int getQty() { return qty; }
    public void setQty(int qty) { this.qty = qty; }
    
    public double getUnitCost() { return unitCost; }
    public void setUnitCost(double unitCost) { this.unitCost = unitCost; }
    
    @Override
    public String toString() {
        return "PurchaseItem [purchaseItemId=" + purchaseItemId + ", receiptId=" + receiptId + 
               ", productId=" + productId + ", qty=" + qty + ", unitCost=" + unitCost + "]";
    }
}