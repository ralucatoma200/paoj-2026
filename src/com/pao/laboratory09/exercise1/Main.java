package com.pao.laboratory09.exercise1;

import java.io.*;
import java.util.*;

public class Main {

    private static final String OUTPUT_FILE = "output/lab09_ex1.ser";

    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US);

        File outputDir = new File("output");
        outputDir.mkdirs();

        int n = sc.nextInt();

        List<Tranzactie> tranzactii = new ArrayList<>();

        for (int i = 0; i < n; i++) {

            int id = sc.nextInt();
            double suma = sc.nextDouble();
            String data = sc.next();
            String contSursa = sc.next();
            String contDestinatie = sc.next();
            TipTranzactie tip = TipTranzactie.valueOf(sc.next());

            Tranzactie t = new Tranzactie(id, suma, data, contSursa, contDestinatie, tip);

            t.note = "procesat";

            tranzactii.add(t);
        }

        try (ObjectOutputStream out =
                     new ObjectOutputStream(
                             new FileOutputStream(OUTPUT_FILE))) {

            out.writeObject(tranzactii);
        }

        List<Tranzactie> lista;

        try (ObjectInputStream in =
                     new ObjectInputStream(
                             new FileInputStream(OUTPUT_FILE))) {

            lista = (List<Tranzactie>) in.readObject();
        }

        while (sc.hasNext()) {

            String cmd = sc.next();

            if (cmd.equals("LIST")) {

                for (Tranzactie t : lista) {
                    System.out.println(t);
                }
            }

            else if (cmd.equals("FILTER")) {

                String prefix = sc.next();
                boolean found = false;

                for (Tranzactie t : lista) {
                    if (t.getData().startsWith(prefix)) {
                        System.out.println(t);
                        found = true;
                    }
                }

                if (!found) {
                    System.out.println("Niciun rezultat.");
                }
            }

            else if (cmd.equals("NOTE")) {

                int id = sc.nextInt();
                boolean found = false;

                for (Tranzactie t : lista) {

                    if (t.getId() == id) {
                        System.out.println(
                                "NOTE[" + id + "]: " + t.getNote()
                        );
                        found = true;
                        break;
                    }
                }

                if (!found) {
                    System.out.println(
                            "NOTE[" + id + "]: not found"
                    );
                }
            }
        }
    }
}