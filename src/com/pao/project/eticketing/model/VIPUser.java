package com.pao.project.eticketing.model;

public class VIPUser extends User {
    private double discount;

    public VIPUser(String name, String email, double discount) {
        super(name, email);
        this.discount = discount;
    }

    @Override
    public String getRole() {
        return "VIP";
    }
}