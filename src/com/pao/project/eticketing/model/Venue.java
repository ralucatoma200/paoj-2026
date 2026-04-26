package com.pao.project.eticketing.model;

public class Venue {
    private String name;
    private String city;

    public Venue(String name, String city) {
        this.name = name;
        this.city = city;
    }

    public String getName() {
        return name;
    }

    public String getCity() {
        return city;
    }
}