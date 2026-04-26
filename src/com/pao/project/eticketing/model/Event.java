package com.pao.project.eticketing.model;
import java.util.Objects;

public class Event implements Comparable<Event> {
    private String name;
    private Venue venue;
    private int capacity;

    public Event(String name, Venue venue, int capacity) {
        this.name = name;
        this.venue = venue;
        this.capacity = capacity;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return name + " - " + venue.getName();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof Event))
            return false;
        Event e = (Event) o;
        return Objects.equals(name, e.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }

    @Override
    public int compareTo(Event o) {
        return this.name.compareTo(o.name);
    }

    public int getCapacity() {
        return capacity;
    }

    public Venue getVenue() {
        return venue;
    }
}