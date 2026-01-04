package com.wareops.entity;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name = "purchase_receipt")
public class PurchaseReceipt {
    @Id
    @Column(name = "receipt_id")
    private int receiptId;
    
    @Column(name = "warehouse_id")
    private int warehouseId;
    
    @Column(name = "supplier_id")
    private int supplierId;
    
    @Temporal(TemporalType.DATE)
    @Column(name = "receipt_date")
    private Date receiptDate;
    
    @Column(name = "invoice_no")
    private String invoiceNo;
    
    @Column(name = "total_amount")
    private double totalAmount;
    
    // Constructors
    public PurchaseReceipt() {}
    
    public PurchaseReceipt(int receiptId, int warehouseId, int supplierId, Date receiptDate, String invoiceNo, double totalAmount) {
        this.receiptId = receiptId;
        this.warehouseId = warehouseId;
        this.supplierId = supplierId;
        this.receiptDate = receiptDate;
        this.invoiceNo = invoiceNo;
        this.totalAmount = totalAmount;
    }
    
    // Getters and Setters
    public int getReceiptId() { return receiptId; }
    public void setReceiptId(int receiptId) { this.receiptId = receiptId; }
    
    public int getWarehouseId() { return warehouseId; }
    public void setWarehouseId(int warehouseId) { this.warehouseId = warehouseId; }
    
    public int getSupplierId() { return supplierId; }
    public void setSupplierId(int supplierId) { this.supplierId = supplierId; }
    
    public Date getReceiptDate() { return receiptDate; }
    public void setReceiptDate(Date receiptDate) { this.receiptDate = receiptDate; }
    
    public String getInvoiceNo() { return invoiceNo; }
    public void setInvoiceNo(String invoiceNo) { this.invoiceNo = invoiceNo; }
    
    public double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(double totalAmount) { this.totalAmount = totalAmount; }
    
    @Override
    public String toString() {
        return "PurchaseReceipt [receiptId=" + receiptId + ", warehouseId=" + warehouseId + 
               ", supplierId=" + supplierId + ", receiptDate=" + receiptDate + 
               ", invoiceNo=" + invoiceNo + ", totalAmount=" + totalAmount + "]";
    }
}