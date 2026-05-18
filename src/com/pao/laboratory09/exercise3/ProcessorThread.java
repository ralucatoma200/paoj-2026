package com.pao.laboratory09.exercise3;

public class ProcessorThread implements Runnable {

    private final CoadaTranzactii coada;
    public volatile boolean activ = true;

    private int totalProcesate = 0;

    public ProcessorThread(CoadaTranzactii coada) {
        this.coada = coada;
    }

    @Override
    public void run() {
        while (activ || !coada.isEmpty()) {

            Tranzactie t = coada.extrage();
            if (t == null) continue;

            try {
                Thread.sleep(80);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            totalProcesate++;
            System.out.println("[Processor] Factura #" + t.getId()
                    + " - " + t.getSuma() + " RON | data");
        }
    }

    public int getTotalProcesate() {
        return totalProcesate;
    }
}