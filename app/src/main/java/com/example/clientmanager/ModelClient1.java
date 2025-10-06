package com.example.clientmanager;

public class ModelClient1 {
    private long id;
    private String name;
    private String phone;
    private String email;
    private double amount;

    public ModelClient1() {}

    public ModelClient1(long id, String name, String phone, String email, double amount) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.email = email;
        this.amount = amount;
    }
    public long getId() { return id; }
    public void setId(long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }
}
