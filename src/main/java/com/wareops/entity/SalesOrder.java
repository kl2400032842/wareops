package com.wareops.entity;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name = "sales_order")
public class SalesOrder {
    @Id
    @Column(name = "order_id")
    private int orderId;
    
    @Column(name = "warehouse_id")
    private int warehouseId;
    
    @Column(name = "customer_id")
    private int customerId;
    
    @Temporal(TemporalType.DATE)
    @Column(name = "order_date")
    private Date orderDate;
    
    @Temporal(TemporalType.DATE)
    @Column(name = "promised_date")
    private Date promisedDate;
    
    @Column(name = "status")
    private String status; // NEW/PACKED/DISPATCHED/CANCELLED
    
    // Constructors
    public SalesOrder() {}
    
    public SalesOrder(int orderId, int warehouseId, int customerId, Date orderDate, Date promisedDate, String status) {
        this.orderId = orderId;
        this.warehouseId = warehouseId;
        this.customerId = customerId;
        this.orderDate = orderDate;
        this.promisedDate = promisedDate;
        this.status = status;
    }
    
    // Getters and Setters
    public int getOrderId() { return orderId; }
    public void setOrderId(int orderId) { this.orderId = orderId; }
    
    public int getWarehouseId() { return warehouseId; }
    public void setWarehouseId(int warehouseId) { this.warehouseId = warehouseId; }
    
    public int getCustomerId() { return customerId; }
    public void setCustomerId(int customerId) { this.customerId = customerId; }
    
    public Date getOrderDate() { return orderDate; }
    public void setOrderDate(Date orderDate) { this.orderDate = orderDate; }
    
    public Date getPromisedDate() { return promisedDate; }
    public void setPromisedDate(Date promisedDate) { this.promisedDate = promisedDate; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    @Override
    public String toString() {
        return "SalesOrder [orderId=" + orderId + ", warehouseId=" + warehouseId + 
               ", customerId=" + customerId + ", orderDate=" + orderDate + 
               ", promisedDate=" + promisedDate + ", status=" + status + "]";
    }
}