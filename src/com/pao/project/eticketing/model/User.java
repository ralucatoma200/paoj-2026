package com.pao.project.eticketing.model;

public class User extends Person {
    public User(String name, String email) {
        super(name, email);
    }

    @Override
    public String getRole() {
        return "USER";
    }
}