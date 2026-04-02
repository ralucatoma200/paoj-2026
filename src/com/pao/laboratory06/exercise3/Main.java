package com.pao.laboratory06.exercise3;

import java.util.*;

public class Main {
    public static void main(String[] args) {

        // Creează și sortează un array de Inginer
        Inginer i1 = new Inginer("Popescu", "Ana", "0711", 5000, 2000);
        Inginer i2 = new Inginer("Ionescu", "Vlad", "0722", 7000, 3000);
        Inginer i3 = new Inginer("Georgescu", "Maria", "0733", 6000, 1500);

        List<Inginer> ingineri = new ArrayList<>(List.of(i1, i2, i3));

        System.out.println("Sortare naturală (nume):");
        Collections.sort(ingineri);
        System.out.println(ingineri);

        System.out.println("\nSortare după salariu:");
        ingineri.sort(new ComparatorInginerSalariu());
        System.out.println(ingineri);

        // Demonstrează accesul la un Inginer doar prin referința de tip PlataOnline
        PlataOnline p = i1;

        p.autentificare("user", "pass");
        System.out.println("Sold: " + p.consultareSold());
        p.efectuarePlata(500);

        // Demonstrează accesul la o PersoanaJuridica prin referința de tip PlataOnlineSMS și stocarea mesajelor trimise, inclusiv cazurile fără telefon sau cu mesaj invalid.
        PersoanaJuridica pj = new PersoanaJuridica("Firma", "SRL", "0744", 10000);

        PlataOnlineSMS sms = pj;

        sms.trimiteSMS("Plata efectuata");
        sms.trimiteSMS(""); // invalid
        sms.trimiteSMS("Alta notificare");

        System.out.println("\nSMS-uri:");
        System.out.println(pj.getSmsTrimise());

        PersoanaJuridica pjFaraTelefon = new PersoanaJuridica("Firma2", "SRL", "", 8000);

        PlataOnlineSMS sms2 = pjFaraTelefon;

        sms2.trimiteSMS("Test 1");
        sms2.trimiteSMS("Test 2");

        System.out.println("\nSMS-uri (fără telefon):");
        System.out.println(pjFaraTelefon.getSmsTrimise());

        // Demonstrează tratarea cazurilor de eroare (ex: trimitere SMS fără telefon, apel pe entitate greșită, autentificare cu user null).
        PlataOnline p2 = new Inginer("Popescu", "Ana", "0711", 5000, 2100);

        try {
            ((PlataOnlineSMS) p2).trimiteSMS("test");
        } catch (ClassCastException e) {
            System.out.println("Eroare: entitatea nu are SMS");
        }

        try {
            p.autentificare(null, "parola");
        } catch (Exception e) {
            System.out.println("Eroare autentificare");
        }

        // Afișează cel puțin o constantă din enumul de constante financiar
        System.out.println("\nTVA = " + ConstanteFinanciare.TVA.getValoare());
    }
}