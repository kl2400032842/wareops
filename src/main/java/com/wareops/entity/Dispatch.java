package com.wareops.entity;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name = "dispatch")
public class Dispatch {
    @Id
    @Column(name = "dispatch_id")
    private int dispatchId;
    
    @Column(name = "warehouse_id")
    private int warehouseId;
    
    @Column(name = "order_id")
    private int orderId;
    
    @Temporal(TemporalType.DATE)
    @Column(name = "dispatch_date")
    private Date dispatchDate;
    
    @Column(name = "courier")
    private String courier;
    
    @Column(name = "tracking_no")
    private String trackingNo;
    
    @Temporal(TemporalType.DATE)
    @Column(name = "delivered_date")
    private Date deliveredDate;
    
    @Column(name = "status")
    private String status; // IN_TRANSIT/DELIVERED/FAILED
    
    // Constructors
    public Dispatch() {}
    
    public Dispatch(int dispatchId, int warehouseId, int orderId, Date dispatchDate, 
                   String courier, String trackingNo, Date deliveredDate, String status) {
        this.dispatchId = dispatchId;
        this.warehouseId = warehouseId;
        this.orderId = orderId;
        this.dispatchDate = dispatchDate;
        this.courier = courier;
        this.trackingNo = trackingNo;
        this.deliveredDate = deliveredDate;
        this.status = status;
    }
    
    // Getters and Setters
    public int getDispatchId() { return dispatchId; }
    public void setDispatchId(int dispatchId) { this.dispatchId = dispatchId; }
    
    public int getWarehouseId() { return warehouseId; }
    public void setWarehouseId(int warehouseId) { this.warehouseId = warehouseId; }
    
    public int getOrderId() { return orderId; }
    public void setOrderId(int orderId) { this.orderId = orderId; }
    
    public Date getDispatchDate() { return dispatchDate; }
    public void setDispatchDate(Date dispatchDate) { this.dispatchDate = dispatchDate; }
    
    public String getCourier() { return courier; }
    public void setCourier(String courier) { this.courier = courier; }
    
    public String getTrackingNo() { return trackingNo; }
    public void setTrackingNo(String trackingNo) { this.trackingNo = trackingNo; }
    
    public Date getDeliveredDate() { return deliveredDate; }
    public void setDeliveredDate(Date deliveredDate) { this.deliveredDate = deliveredDate; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    @Override
    public String toString() {
        return "Dispatch [dispatchId=" + dispatchId + ", warehouseId=" + warehouseId + 
               ", orderId=" + orderId + ", dispatchDate=" + dispatchDate + 
               ", courier=" + courier + ", trackingNo=" + trackingNo + 
               ", deliveredDate=" + deliveredDate + ", status=" + status + "]";
    }
}