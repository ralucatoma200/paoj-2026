package com.pao.project.eticketing.service;
import com.pao.project.eticketing.exception.TicketNotAvailableException;
import com.pao.project.eticketing.model.Event;
import com.pao.project.eticketing.model.Ticket;

import java.util.*;

public class TicketService {
    private static TicketService instance;
    private Map<String, List<Ticket>> ticketsByUser = new HashMap<>();

    private TicketService() {}

    public static TicketService getInstance() {
        if (instance == null)
            instance = new TicketService();
        return instance;
    }

    public void buyTicket(Ticket t) throws TicketNotAvailableException {
        long sold = countTicketsForEvent(t.getEvent());

        if (sold >= t.getEvent().getCapacity()) {
            throw new TicketNotAvailableException("Nu mai sunt locuri pentru: " + t.getEvent().getName());
        }
        ticketsByUser
                .computeIfAbsent(t.getUser().getName(), k -> new ArrayList<>())
                .add(t);
    }

    public List<Ticket> getTickets(String user) {
        return ticketsByUser.getOrDefault(user, new ArrayList<>());
    }

    public long countTicketsForEvent(Event event) {
        return ticketsByUser.values().stream()
                .flatMap(List::stream)
                .filter(t -> t.getEvent().equals(event))
                .count();
    }

    public List<Ticket> getAllTickets() {
        return ticketsByUser.values().stream()
                .flatMap(List::stream)
                .toList();
    }

    public void cancelTicket(String ticketId) {
        ticketsByUser.values().forEach(list ->
                list.removeIf(t -> t.getId().getId().equals(ticketId))
        );
    }

    public Ticket findTicketById(String id) {
        return ticketsByUser.values().stream()
                .flatMap(List::stream)
                .filter(t -> t.getId().getId().equals(id))
                .findFirst()
                .orElse(null);
    }

}