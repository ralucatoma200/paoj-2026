package com.pao.laboratory07.exercise3;

import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());

        List<Comanda> comenzi = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            String[] t = sc.nextLine().split(" ");

            switch (t[0]) {
                case "STANDARD" -> {
                    comenzi.add(new ComandaStandard(
                            t[1],
                            Double.parseDouble(t[2]),
                            t[3]
                    ));
                }
                case "DISCOUNTED" -> {
                    comenzi.add(new ComandaRedusa(
                            t[1],
                            Double.parseDouble(t[2]),
                            Integer.parseInt(t[3]),
                            t[4]
                    ));
                }
                case "GIFT" -> {
                    comenzi.add(new ComandaGratuita(
                            t[1],
                            t[2]
                    ));
                }
            }
        }

        comenzi.forEach(c -> System.out.println(c.descriere()));
        System.out.println();

        while (true) {
            String line = sc.nextLine();

            if (line.equals("QUIT")) break;

            if (line.equals("STATS")) {
                System.out.println("--- STATS ---");

                Map<String, Double> medii = comenzi.stream()
                        .collect(Collectors.groupingBy(
                                c -> {
                                    if (c instanceof ComandaStandard) return "STANDARD";
                                    if (c instanceof ComandaRedusa) return "DISCOUNTED";
                                    return "GIFT";
                                },
                                Collectors.averagingDouble(Comanda::pretFinal)
                        ));

                medii.forEach((k, v) ->
                        System.out.printf(java.util.Locale.US,
                                "%s: medie = %.2f lei\n", k, v));
                System.out.println();
            }

            else if (line.startsWith("FILTER")) {
                double prag = Double.parseDouble(line.split(" ")[1]);

                System.out.printf(java.util.Locale.US,
                        "--- FILTER (>= %.2f) ---\n", prag);

                comenzi.stream()
                        .filter(c -> c.pretFinal() >= prag)
                        .forEach(c -> System.out.println(formatSimplu(c)));

                System.out.println();
            }

            else if (line.equals("SORT")) {
                System.out.println("--- SORT (by client, then by pret) ---");

                comenzi.stream()
                        .sorted(Comparator
                                .comparing((Comanda c) -> c.client)
                                .thenComparing(Comanda::pretFinal))
                        .forEach(c -> System.out.println(formatSimplu(c)));

                System.out.println();
            }

            else if (line.equals("SPECIAL")) {
                System.out.println("--- SPECIAL (discount > 15%) ---");

                comenzi.stream()
                        .filter(c -> c instanceof ComandaRedusa cr && cr.getDiscount() > 15)
                        .forEach(c -> System.out.println(formatSimplu(c)));

                System.out.println();
            }
        }
    }

    private static String formatSimplu(Comanda c) {
        if (c instanceof ComandaStandard)
            return String.format(java.util.Locale.US,
                    "STANDARD: %s, pret: %.2f lei - client: %s",
                    c.nume, c.pretFinal(), c.client);

        if (c instanceof ComandaRedusa cr)
            return String.format(java.util.Locale.US,
                    "DISCOUNTED: %s, pret: %.2f lei (-%d%%) - client: %s",
                    c.nume, c.pretFinal(), cr.getDiscount(), c.client);

        return String.format(
                "GIFT: %s, gratuit - client: %s",
                c.nume, c.client);
    }
}