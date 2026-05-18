package com.pao.laboratory09.exercise3;

public class Tranzactie {
    private final int id;
    private final int suma;

    public Tranzactie(int id, int suma) {
        this.id = id;
        this.suma = suma;
    }

    public int getId() {
        return id;
    }

    public int getSuma() {
        return suma;
    }
}