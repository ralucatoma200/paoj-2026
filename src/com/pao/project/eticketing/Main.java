package com.pao.project.eticketing;

import com.pao.project.eticketing.model.*;
import com.pao.project.eticketing.service.*;
import com.pao.project.eticketing.exception.*;

import java.util.List;

public class Main {
    public static void main(String[] args) {

        EventService eventService = EventService.getInstance();
        TicketService ticketService = TicketService.getInstance();

        try {
            // Adauga locatie
            Venue v1 = new Venue("Sala Polivalenta", "Cluj");
            Venue v2 = new Venue("Arena Nationala", "Bucuresti");

            // Adauga eveniment
            Event e1 = new Event("Concert Pop", v1, 100);
            Event e2 = new Event("Festival Techno", v2, 200);

            eventService.addEvent(e1);
            eventService.addEvent(e2);
            eventService.addEvent(e2);

            // Listeaza toate evenimentele alfabetic
            System.out.println("\nEvenimente actuale:");
            eventService.getAll().stream()
                    .sorted()
                    .forEach(System.out::println);

            // Cauta eveniment dupa nume
            System.out.println("\nCautare eveniment:");
            Event found = eventService.findEvent("Concert Pop");
            System.out.println(found);

            System.out.println("\nEventNotFoundException:");
            try {
                eventService.findEvent("Nonexistent Event");
            } catch (EventNotFoundException e) {
                System.out.println("Exceptie Event: " + e.getMessage());
            }

            // Creeaza persoane
            User user = new User("Raluca", "raluca@gmail.com");
            VIPUser vip = new VIPUser("Mara", "mara@gmail.com", 0.2);
            Admin admin = new Admin("Razvan", "razvan@gmail.com");

            // Afiseaza persoane
            System.out.println("\nPersoane inregistrate in sistem:");
            System.out.println(user.getName() + " - " + user.getRole());
            System.out.println(vip.getName() + " - " + vip.getRole());
            System.out.println(admin.getName() + " - " + admin.getRole());

            // Cumpara bilet
            Ticket t1 = new Ticket(new TicketId("T1"), e1, user);
            Ticket t2 = new Ticket(new TicketId("T2"), e2, vip);
            Ticket t3 = new Ticket(new TicketId("T3"), e2, user);

            ticketService.buyTicket(t1);
            ticketService.buyTicket(t2);
            ticketService.buyTicket(t3);

            System.out.println("\nTicketNotAvailableException:");
            try {
                Event smallEvent = new Event("Concert restrans", new Venue("Club", "Cluj"), 1);

                Ticket a = new Ticket(new TicketId("A1"), smallEvent, user);
                Ticket b = new Ticket(new TicketId("A2"), smallEvent, vip);

                ticketService.buyTicket(a);
                ticketService.buyTicket(b);

            } catch (TicketNotAvailableException e) {
                System.out.println("Exceptie Ticket: " + e.getMessage());
            }

            // Listeaza biletele unui client
            System.out.println("\nBiletele Ralucai:");
            ticketService.getTickets("Raluca").forEach(System.out::println);

            // Listeaza toate biletele
            System.out.println("\nToate biletele din sistem:");
            ticketService.getAllTickets().forEach(System.out::println);

            // Cauta bilet dupa ID
            System.out.println("\nCautare bilet cu ID T2:");
            Ticket foundTicket = ticketService.findTicketById("T2");
            System.out.println(foundTicket != null ? foundTicket : "Bilet inexistent");

            // Sterge bilet dupa ID
            ticketService.cancelTicket("T1");

            // Verifica dupa stergere
            System.out.println("\nBilete dupa stergere:");
            ticketService.getAllTickets().forEach(System.out::println);

            // Verifica locuri disponibile
            System.out.println("\nLocuri disponibile pentru Concert Pop:");
            long sold = ticketService.countTicketsForEvent(e1);
            int available = e1.getCapacity() - (int) sold;
            System.out.println(e1.getName() + " - " + available);

            // Afișeaza evenimente după locatie
            System.out.println("\nEvenimente in Bucuresti:");
            eventService.getAll().stream()
                    .filter(e -> e.getVenue().getCity().equals("Bucuresti"))
                    .forEach(System.out::println);

            // Sterge eveniment
            eventService.deleteEvent("Festival Techno");
            System.out.println("\nDupa stergere:");
            eventService.getAll().forEach(System.out::println);

            // Anuleaza bilet
            System.out.println("\nAnulare bilet T1");
            List<Ticket> tickets = ticketService.getTickets("Raluca");
            if (!tickets.isEmpty()) {
                tickets.remove(0);
            }

            System.out.println("Bilete ramase:");
            ticketService.getTickets("Raluca").forEach(System.out::println);

        } catch (EventNotFoundException | TicketNotAvailableException e) {
            System.out.println(e.getMessage());
        }
    }
}