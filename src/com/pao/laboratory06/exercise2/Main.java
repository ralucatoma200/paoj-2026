package com.pao.laboratory06.exercise2;

import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();

        List<Colaborator> colaboratori = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            String tip = in.next();
            Colaborator c = switch (tip) {
                case "CIM" -> {
                    CIMColaborator obj = new CIMColaborator();
                    obj.citeste(in);
                    yield obj;
                }
                case "PFA" -> {
                    PFAColaborator obj = new PFAColaborator();
                    obj.citeste(in);
                    yield obj;
                }
                case "SRL" -> {
                    SRLColaborator obj = new SRLColaborator();
                    obj.citeste(in);
                    yield obj;
                }
                default -> throw new IllegalArgumentException("Tip necunoscut: " + tip);
            };
            colaboratori.add(c);
        }

        // afișare sortată pe tip
        for (TipColaborator t : TipColaborator.values()) {
            colaboratori.stream()
                    .filter(c -> c.getTip() == t)
                    .sorted(Comparator.comparingDouble(Colaborator::calculeazaVenitNetAnual)
                            .reversed())
                    .forEach(Colaborator::afiseaza);
        }

        // maxim
        Colaborator max = colaboratori.stream()
                .max(Comparator.comparingDouble(Colaborator::calculeazaVenitNetAnual))
                .orElse(null);

        System.out.print("\nColaborator cu venit net maxim: ");
        if (max != null) max.afiseaza();

        // persoane juridice
        System.out.println("\nColaboratori persoane juridice:");
        colaboratori.stream()
                .filter(c -> c instanceof PersoanaJuridica)
                .sorted(Comparator.comparingDouble(Colaborator::calculeazaVenitNetAnual)
                        .reversed())
                .forEach(Colaborator::afiseaza);

        // statistici
        System.out.println("\nSume și număr colaboratori pe tip:");

        Map<TipColaborator, Double> suma = new EnumMap<>(TipColaborator.class);
        Map<TipColaborator, Integer> numar = new EnumMap<>(TipColaborator.class);

        for (TipColaborator t : TipColaborator.values()) {
            suma.put(t, 0.0);
            numar.put(t, 0);
        }

        for (Colaborator c : colaboratori) {
            TipColaborator t = c.getTip();
            suma.put(t, suma.get(t) + c.calculeazaVenitNetAnual());
            numar.put(t, numar.get(t) + 1);
        }

        for (TipColaborator t : TipColaborator.values()) {
            double sumaTip = suma.get(t);
            int nrTip = numar.get(t);

            if (sumaTip == 0) {
                System.out.printf("%s: suma = nu lei, număr = null%n", t);
            } else {
                System.out.printf(Locale.US, "%s: suma = %.2f lei, număr = %d%n", t, sumaTip, nrTip);
            }
        }
    }
}