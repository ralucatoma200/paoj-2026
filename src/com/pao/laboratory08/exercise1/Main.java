package com.pao.laboratory08.exercise1;

import java.io.*;
import java.util.*;

public class Main {

    private static final String FILE_PATH = "src/com/pao/laboratory08/tests/studenti.txt";

    public static void main(String[] args) throws Exception {

        List<Student> studenti = new ArrayList<>();

        BufferedReader br = new BufferedReader(new FileReader(FILE_PATH));
        String linie;

        while ((linie = br.readLine()) != null) {

            if (linie.trim().isEmpty()) continue;

            String[] parts = linie.split(",");

            if (parts.length < 4) continue;

            String nume = parts[0].trim();
            int varsta = Integer.parseInt(parts[1].trim());
            String oras = parts[2].trim();
            String strada = parts[3].trim();

            Adresa adresa = new Adresa(oras, strada);
            Student student = new Student(nume, varsta, adresa);

            studenti.add(student);
        }

        br.close();

        Scanner scanner = new Scanner(System.in);
        String input = scanner.nextLine().trim();

        if (input.isEmpty()) return;

        String[] cmdParts = input.split(" ", 2);
        String comanda = cmdParts[0];

        if (comanda.equals("PRINT")) {
            for (Student s : studenti) {
                System.out.println(s);
            }
        }

        else if (comanda.equals("SHALLOW")) {

            if (cmdParts.length < 2) return;

            String nume = cmdParts[1];

            Student original = null;
            for (Student s : studenti) {
                if (s.getNume().equals(nume)) {
                    original = s;
                    break;
                }
            }

            if (original == null) return;

            Student clona = original.shallowClone();
            clona.getAdresa().setOras("MODIFICAT");

            System.out.println("Original: " + original);
            System.out.println("Clona: " + clona);
        }

        else if (comanda.equals("DEEP")) {

            if (cmdParts.length < 2) return;

            String nume = cmdParts[1];

            Student original = null;
            for (Student s : studenti) {
                if (s.getNume().equals(nume)) {
                    original = s;
                    break;
                }
            }

            if (original == null) return;

            Student clona = original.deepClone();
            clona.getAdresa().setOras("MODIFICAT");

            System.out.println("Original: " + original);
            System.out.println("Clona: " + clona);
        }
    }
}