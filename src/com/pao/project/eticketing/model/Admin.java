package com.pao.project.eticketing.model;

import com.pao.project.eticketing.service.EventService;

public class Admin extends Person {

    public Admin(String name, String email) {
        super(name, email);
    }

    @Override
    public String getRole() {
        return "ADMIN";
    }

    public void deleteEvent(EventService service, String name) {
        service.deleteEvent(name);
        System.out.println("Adminul a șters evenimentul: " + name);
    }
}