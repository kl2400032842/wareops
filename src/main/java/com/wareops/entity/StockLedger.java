package com.wareops.entity;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name = "stock_ledger")
public class StockLedger {
    @Id
    @Column(name = "ledger_id")
    private int ledgerId;
    
    @Column(name = "warehouse_id")
    private int warehouseId;
    
    @Column(name = "product_id")
    private int productId;
    
    @Temporal(TemporalType.DATE)
    @Column(name = "movement_date")
    private Date movementDate;
    
    @Column(name = "movement_type")
    private String movementType; // IN/OUT/ADJUST
    
    @Column(name = "qty")
    private int qty;
    
    @Column(name = "ref_type")
    private String refType; // RECEIPT/ORDER/RETURN
    
    @Column(name = "ref_id")
    private int refId;
    
    // Constructors
    public StockLedger() {}
    
    public StockLedger(int ledgerId, int warehouseId, int productId, Date movementDate, 
                      String movementType, int qty, String refType, int refId) {
        this.ledgerId = ledgerId;
        this.warehouseId = warehouseId;
        this.productId = productId;
        this.movementDate = movementDate;
        this.movementType = movementType;
        this.qty = qty;
        this.refType = refType;
        this.refId = refId;
    }
    
    // Getters and Setters
    public int getLedgerId() { return ledgerId; }
    public void setLedgerId(int ledgerId) { this.ledgerId = ledgerId; }
    
    public int getWarehouseId() { return warehouseId; }
    public void setWarehouseId(int warehouseId) { this.warehouseId = warehouseId; }
    
    public int getProductId() { return productId; }
    public void setProductId(int productId) { this.productId = productId; }
    
    public Date getMovementDate() { return movementDate; }
    public void setMovementDate(Date movementDate) { this.movementDate = movementDate; }
    
    public String getMovementType() { return movementType; }
    public void setMovementType(String movementType) { this.movementType = movementType; }
    
    public int getQty() { return qty; }
    public void setQty(int qty) { this.qty = qty; }
    
    public String getRefType() { return refType; }
    public void setRefType(String refType) { this.refType = refType; }
    
    public int getRefId() { return refId; }
    public void setRefId(int refId) { this.refId = refId; }
    
    @Override
    public String toString() {
        return "StockLedger [ledgerId=" + ledgerId + ", warehouseId=" + warehouseId + 
               ", productId=" + productId + ", movementDate=" + movementDate + 
               ", movementType=" + movementType + ", qty=" + qty + 
               ", refType=" + refType + ", refId=" + refId + "]";
    }
}