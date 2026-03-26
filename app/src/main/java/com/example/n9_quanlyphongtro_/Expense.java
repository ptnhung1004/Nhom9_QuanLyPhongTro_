package com.example.n9_quanlyphongtro_;

public class Expense {
    private String title;
    private String date;
    private String category;
    private String amount;
    private boolean isValid;

    public Expense(String title, String date, String category, String amount, boolean isValid) {
        this.title = title;
        this.date = date;
        this.category = category;
        this.amount = amount;
        this.isValid = isValid;
    }

    public String getTitle() { return title; }
    public String getDate() { return date; }
    public String getCategory() { return category; }
    public String getAmount() { return amount; }
    public boolean isValid() { return isValid; }
    public void setValid(boolean valid) { isValid = valid; }
}
