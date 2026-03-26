package com.example.n9_quanlyphongtro_;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "contracts")
public class ContractEntity {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private String tenantName;
    private String roomNumber;
    private String contractCode;
    private String startDate;
    private String endDate;
    private String rentPrice;
    private int tenantCount;
    private boolean isActive;
    private String phone;
    private String address;
    private String cccd;
    private String deposit;

    public ContractEntity(String tenantName, String roomNumber, String contractCode,
                          String startDate, String endDate, String rentPrice, int tenantCount,
                          boolean isActive, String phone, String address, String cccd, String deposit) {
        this.tenantName = tenantName;
        this.roomNumber = roomNumber;
        this.contractCode = contractCode;
        this.startDate = startDate;
        this.endDate = endDate;
        this.rentPrice = rentPrice;
        this.tenantCount = tenantCount;
        this.isActive = isActive;
        this.phone = phone;
        this.address = address;
        this.cccd = cccd;
        this.deposit = deposit;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public String getTenantName() { return tenantName; }
    public void setTenantName(String tenantName) { this.tenantName = tenantName; }
    
    public String getRoomNumber() { return roomNumber; }
    public void setRoomNumber(String roomNumber) { this.roomNumber = roomNumber; }
    
    public String getContractCode() { return contractCode; }
    public void setContractCode(String contractCode) { this.contractCode = contractCode; }
    
    public String getStartDate() { return startDate; }
    public void setStartDate(String startDate) { this.startDate = startDate; }
    
    public String getEndDate() { return endDate; }
    public void setEndDate(String endDate) { this.endDate = endDate; }
    
    public String getRentPrice() { return rentPrice; }
    public void setRentPrice(String rentPrice) { this.rentPrice = rentPrice; }
    
    public int getTenantCount() { return tenantCount; }
    public void setTenantCount(int tenantCount) { this.tenantCount = tenantCount; }
    
    public boolean isActive() { return isActive; }
    public void setActive(boolean active) { isActive = active; }
    
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    
    public String getCccd() { return cccd; }
    public void setCccd(String cccd) { this.cccd = cccd; }
    
    public String getDeposit() { return deposit; }
    public void setDeposit(String deposit) { this.deposit = deposit; }
    
    public void setMonthlyRent(String rentPrice) { this.rentPrice = rentPrice; }
}
