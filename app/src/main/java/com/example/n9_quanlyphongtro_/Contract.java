package com.example.n9_quanlyphongtro_;

public class Contract {
    private String id;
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

    public Contract(String id, String tenantName, String roomNumber, String contractCode,
                    String startDate, String endDate, String rentPrice, int tenantCount, 
                    boolean isActive, String phone, String address, String cccd, String deposit) {
        this.id = id;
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

    public String getId() { return id; }
    public String getTenantName() { return tenantName; }
    public String getRoomNumber() { return roomNumber; }
    public String getContractCode() { return contractCode; }
    public String getStartDate() { return startDate; }
    public String getEndDate() { return endDate; }
    public String getRentPrice() { return rentPrice; }
    public int getTenantCount() { return tenantCount; }
    public boolean isActive() { return isActive; }
    public String getPhone() { return phone; }
    public String getAddress() { return address; }
    public String getCccd() { return cccd; }
    public String getDeposit() { return deposit; }
}
