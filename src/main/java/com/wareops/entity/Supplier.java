package com.wareops.entity;

import javax.persistence.*;

@Entity
@Table(name = "supplier")
public class Supplier {
    @Id
    @Column(name = "supplier_id")
    private int supplierId;
    
    @Column(name = "name", nullable = false)
    private String name;
    
    @Column(name = "gst_number")
    private String gstNumber;
    
    @Column(name = "phone")
    private String phone;
    
    @Column(name = "city")
    private String city;
    
    @Column(name = "status")
    private String status; // ACTIVE/INACTIVE
    
    // Constructors
    public Supplier() {}
    
    public Supplier(int supplierId, String name, String gstNumber, String phone, String city, String status) {
        this.supplierId = supplierId;
        this.name = name;
        this.gstNumber = gstNumber;
        this.phone = phone;
        this.city = city;
        this.status = status;
    }
    
    // Getters and Setters
    public int getSupplierId() { return supplierId; }
    public void setSupplierId(int supplierId) { this.supplierId = supplierId; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getGstNumber() { return gstNumber; }
    public void setGstNumber(String gstNumber) { this.gstNumber = gstNumber; }
    
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    @Override
    public String toString() {
        return "Supplier [supplierId=" + supplierId + ", name=" + name + ", gstNumber=" + gstNumber + 
               ", phone=" + phone + ", city=" + city + ", status=" + status + "]";
    }
}