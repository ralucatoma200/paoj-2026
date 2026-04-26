package com.pao.project.eticketing.model;

public class Ticket {
    private TicketId id;
    private Event event;
    private User user;

    public Ticket(TicketId id, Event event, User user) {
        this.id = id;
        this.event = event;
        this.user = user;
    }

    public User getUser() {
        return user;
    }

    @Override
    public String toString() {
        return "Bilet cu " + "id = " + id.getId() + ", eveniment = " + event.getName() + ", user = " + user.getName();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Ticket)) return false;
        Ticket ticket = (Ticket) o;
        return id.getId().equals(ticket.id.getId());
    }
    @Override
    public int hashCode() {
        return id.getId().hashCode();
    }
    public Event getEvent() {
        return event;
    }

    public TicketId getId() {
        return id;
    }
}