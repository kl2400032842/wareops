package com.wareops.entity;

import javax.persistence.*;

@Entity
@Table(name = "warehouse")
public class Warehouse {
    @Id
    @Column(name = "warehouse_id")
    private int warehouseId;
    
    @Column(name = "name", nullable = false)
    private String name;
    
    @Column(name = "city")
    private String city;
    
    @Column(name = "status")
    private String status; // ACTIVE/INACTIVE
    
    // Constructors
    public Warehouse() {}
    
    public Warehouse(int warehouseId, String name, String city, String status) {
        this.warehouseId = warehouseId;
        this.name = name;
        this.city = city;
        this.status = status;
    }
    
    // Getters and Setters
    public int getWarehouseId() { return warehouseId; }
    public void setWarehouseId(int warehouseId) { this.warehouseId = warehouseId; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    @Override
    public String toString() {
        return "Warehouse [warehouseId=" + warehouseId + ", name=" + name + ", city=" + city + ", status=" + status + "]";
    }
}