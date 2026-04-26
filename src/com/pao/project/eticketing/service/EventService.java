package com.pao.project.eticketing.service;

import com.pao.project.eticketing.exception.EventNotFoundException;
import com.pao.project.eticketing.model.Event;
import java.util.*;

public class EventService {
    private static EventService instance;
    private Set<Event> events = new HashSet<>();

    private EventService() {}

    public static EventService getInstance() {
        if (instance == null)
            instance = new EventService();
        return instance;
    }

    public void addEvent(Event e) {
        if (!events.add(e)) {
            System.out.println("Evenimentul e deja existent");
        }
    }

    public void deleteEvent(String name) {
        events.removeIf(e -> e.getName().equals(name));
    }

    public Event findEvent(String name) throws EventNotFoundException {
        return events.stream()
                .filter(e -> e.getName().equals(name))
                .findFirst()
                .orElseThrow(() -> new EventNotFoundException("Evenimentul nu a fost gasit"));
    }

    public List<Event> getAll() {
        return new ArrayList<>(events);
    }
}