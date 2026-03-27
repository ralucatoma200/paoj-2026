package com.pao.laboratory05.angajati;
import java.util.Scanner;

/**
 * Exercise 3 — Angajați
 *
 * Cerințele complete se află în:
 *   src/com/pao/laboratory05/Readme.md  →  secțiunea "Exercise 3 — Angajați"
 *
 * Creează fișierele de la zero în acest pachet, apoi rulează Main.java
 * pentru a verifica output-ul așteptat din Readme.
 */
public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        AngajatService service = AngajatService.getInstance();

        while (true) {
            System.out.println("\n===== Gestionare Angajați =====");
            System.out.println("1. Adaugă angajat");
            System.out.println("2. Listare după salariu");
            System.out.println("3. Caută după departament");
            System.out.println("0. Ieșire");
            System.out.print("Opțiune: ");

            int opt = scanner.nextInt();
            scanner.nextLine();

            switch (opt) {

                case 1:
                    System.out.print("Nume: ");
                    String nume = scanner.nextLine();

                    System.out.print("Departament: ");
                    String dep = scanner.nextLine();

                    System.out.print("Locație: ");
                    String loc = scanner.nextLine();

                    System.out.print("Salariu: ");
                    double salariu = scanner.nextDouble();
                    scanner.nextLine();

                    Departament d = new Departament(dep, loc);
                    Angajat a = new Angajat(nume, d, salariu);

                    service.addAngajat(a);
                    break;

                case 2:
                    System.out.println("\n--- Sortare după salariu ---");
                    service.listBySalary();
                    break;

                case 3:
                    System.out.print("Departament căutat: ");
                    String cautare = scanner.nextLine();
                    service.findByDepartament(cautare);
                    break;

                case 0:
                    System.out.println("Ieșire...");
                    return;

                default:
                    System.out.println("Opțiune invalidă!");
            }
        }
    }
}
