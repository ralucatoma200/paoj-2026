package com.pao.laboratory11.exercise3;

import com.pao.laboratory11.exercise3.Transaction;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<Transaction> data = List.of(
                new Transaction(1, new BigDecimal("200.00"), LocalDate.of(2026,5,1), "RO", "WEB"),
                new Transaction(2, new BigDecimal("500.00"), LocalDate.of(2026,5,2), "RO", "ATM"),
                new Transaction(3, new BigDecimal("1200.00"), LocalDate.of(2026,5,3), "NG", "CRYPTO"),
                new Transaction(4, new BigDecimal("50.00"), LocalDate.of(2026,5,4), "RO", "APP")
        );

        Snapshot snap = data.stream()
                .collect(CustomCollector.toSnapshot(3));

        System.out.println("TOTAL: " + snap.getTotalAmount());
        snap.getCountByCountry()
                .forEach((k, v) -> System.out.println(k + " -> " + v));
        snap.getCountByChannel().entrySet().stream()
                .sorted((a,b) -> Long.compare(b.getValue(), a.getValue()))
                .forEach(e -> System.out.println(e.getKey() + " = " + e.getValue()));
        snap.getTopTransactions()
                .forEach(System.out::println);
    }
}