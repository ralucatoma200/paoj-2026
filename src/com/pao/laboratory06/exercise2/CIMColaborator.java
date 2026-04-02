package com.pao.laboratory06.exercise2;

import java.util.Locale;
import java.util.Scanner;

public class CIMColaborator extends PersoanaFizica {
    private boolean bonus;

    @Override
    public void citeste(Scanner in) {
        nume = in.next();
        prenume = in.next();
        venitBrutLunar = in.nextDouble();

        if (in.hasNext()) {
            String b = in.next();
            bonus = b.equals("DA");
        } else {
            bonus = false;
        }
    }

    @Override
    public boolean areBonus() {
        return bonus;
    }

    @Override
    public double calculeazaVenitNetAnual() {
        double baza = venitBrutLunar * 12 * 0.55;
        if (bonus) {
            baza *= 1.10;
        }
        return baza;
    }

    @Override
    public void afiseaza() {
        System.out.printf(Locale.US,"CIM: %s %s, venit net anual: %.2f lei\n",
                nume, prenume, calculeazaVenitNetAnual());
    }

    @Override
    public String tipContract() {
        return "CIM";
    }

    @Override
    public TipColaborator getTip() {
        return TipColaborator.CIM;
    }
}