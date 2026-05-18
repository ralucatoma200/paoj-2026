package com.pao.laboratory09.exercise3;

public class ATMThread extends Thread {

    private final int id;
    private final CoadaTranzactii coada;

    public ATMThread(int id, CoadaTranzactii coada) {
        this.id = id;
        this.coada = coada;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 4; i++) {
            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            Tranzactie t = new Tranzactie(i, (int) (Math.random() * 500 + 50));

            coada.adauga(t, id);
            System.out.println("[ATM-" + id + "] trimite: Tranzactie #" + t.getId() + " suma " + t.getSuma() + " RON");
        }
    }
}