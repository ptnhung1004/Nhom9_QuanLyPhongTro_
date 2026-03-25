package com.example.n9_quanlyphongtro_.hoadon;

public class Invoice {
    private String id;
    private String customerName;
    private String room;
    private String monthYear;
    private long totalAmount;
    private int status; // 0: Chưa thanh toán, 1: Đã thanh toán, 2: Đã huỷ

    public Invoice(String id, String customerName, String room, String monthYear, long totalAmount, int status) {
        this.id = id;
        this.customerName = customerName;
        this.room = room;
        this.monthYear = monthYear;
        this.totalAmount = totalAmount;
        this.status = status;
    }

    public String getCustomerName() { return customerName; }
    public String getRoom() { return room; }
    public String getMonthYear() { return monthYear; }
    public long getTotalAmount() { return totalAmount; }
    public int getStatus() { return status; }
    public void setStatus(int status) { this.status = status; }
}
