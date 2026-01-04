package com.wareops.entity;

import javax.persistence.*;

@Entity
@Table(name = "bin")
public class Bin {
    @Id
    @Column(name = "bin_id")
    private int binId;
    
    @Column(name = "warehouse_id")
    private int warehouseId;
    
    @Column(name = "code", nullable = false)
    private String code;
    
    @Column(name = "zone")
    private String zone;
    
    @Column(name = "capacity")
    private int capacity;
    
    @Column(name = "status")
    private String status; // AVAILABLE/OCCUPIED
    
    // Constructors
    public Bin() {}
    
    public Bin(int binId, int warehouseId, String code, String zone, int capacity, String status) {
        this.binId = binId;
        this.warehouseId = warehouseId;
        this.code = code;
        this.zone = zone;
        this.capacity = capacity;
        this.status = status;
    }
    
    // Getters and Setters
    public int getBinId() { return binId; }
    public void setBinId(int binId) { this.binId = binId; }
    
    public int getWarehouseId() { return warehouseId; }
    public void setWarehouseId(int warehouseId) { this.warehouseId = warehouseId; }
    
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    
    public String getZone() { return zone; }
    public void setZone(String zone) { this.zone = zone; }
    
    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) { this.capacity = capacity; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    @Override
    public String toString() {
        return "Bin [binId=" + binId + ", warehouseId=" + warehouseId + ", code=" + code + 
               ", zone=" + zone + ", capacity=" + capacity + ", status=" + status + "]";
    }
}