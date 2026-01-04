package com.wareops.entity;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name = "return_log")
public class ReturnLog {
    @Id
    @Column(name = "return_id")
    private int returnId;
    
    @Column(name = "warehouse_id")
    private int warehouseId;
    
    @Column(name = "order_id")
    private int orderId;
    
    @Column(name = "product_id")
    private int productId;
    
    @Temporal(TemporalType.DATE)
    @Column(name = "return_date")
    private Date returnDate;
    
    @Column(name = "qty")
    private int qty;
    
    @Column(name = "reason")
    private String reason;
    
    @Column(name = "refund_amount")
    private double refundAmount;
    
    @Column(name = "status")
    private String status; // OPEN/CLOSED
    
    // Constructors
    public ReturnLog() {}
    
    public ReturnLog(int returnId, int warehouseId, int orderId, int productId, 
                    Date returnDate, int qty, String reason, double refundAmount, String status) {
        this.returnId = returnId;
        this.warehouseId = warehouseId;
        this.orderId = orderId;
        this.productId = productId;
        this.returnDate = returnDate;
        this.qty = qty;
        this.reason = reason;
        this.refundAmount = refundAmount;
        this.status = status;
    }
    
    // Getters and Setters
    public int getReturnId() { return returnId; }
    public void setReturnId(int returnId) { this.returnId = returnId; }
    
    public int getWarehouseId() { return warehouseId; }
    public void setWarehouseId(int warehouseId) { this.warehouseId = warehouseId; }
    
    public int getOrderId() { return orderId; }
    public void setOrderId(int orderId) { this.orderId = orderId; }
    
    public int getProductId() { return productId; }
    public void setProductId(int productId) { this.productId = productId; }
    
    public Date getReturnDate() { return returnDate; }
    public void setReturnDate(Date returnDate) { this.returnDate = returnDate; }
    
    public int getQty() { return qty; }
    public void setQty(int qty) { this.qty = qty; }
    
    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }
    
    public double getRefundAmount() { return refundAmount; }
    public void setRefundAmount(double refundAmount) { this.refundAmount = refundAmount; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    @Override
    public String toString() {
        return "ReturnLog [returnId=" + returnId + ", warehouseId=" + warehouseId + 
               ", orderId=" + orderId + ", productId=" + productId + 
               ", returnDate=" + returnDate + ", qty=" + qty + 
               ", reason=" + reason + ", refundAmount=" + refundAmount + 
               ", status=" + status + "]";
    }
}