package com.example.n9_quanlyphongtro_;

public class Room {
    private String id;
    private String name;
    private String status; // e.g., "Đã thuê", "Còn trống"
    private double price;

    public Room(String id, String name, String status, double price) {
        this.id = id;
        this.name = name;
        this.status = status;
        this.price = price;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}
