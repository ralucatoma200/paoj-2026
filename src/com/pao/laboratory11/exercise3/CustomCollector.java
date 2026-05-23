package com.pao.laboratory11.exercise3;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collector;

public class CustomCollector {

    public static Collector<Transaction, ?, Snapshot> toSnapshot(int topN) {

        class Agg {
            Map<String, Long> country = new HashMap<>();
            Map<String, Long> channel = new HashMap<>();
            BigDecimal total = BigDecimal.ZERO;
            List<Transaction> all = new ArrayList<>();
        }

        return Collector.of(
                Agg::new,

                (agg, tx) -> {
                    agg.total = agg.total.add(tx.getAmount());
                    agg.country.merge(tx.getCountry(), 1L, Long::sum);
                    agg.channel.merge(tx.getChannel(), 1L, Long::sum);
                    agg.all.add(tx);
                },

                (a, b) -> {
                    a.total = a.total.add(b.total);

                    b.country.forEach((k, v) ->
                            a.country.merge(k, v, Long::sum));

                    b.channel.forEach((k, v) ->
                            a.channel.merge(k, v, Long::sum));

                    a.all.addAll(b.all);

                    return a;
                },

                agg -> {
                    List<Transaction> top = agg.all.stream()
                            .sorted(Comparator
                                    .comparing(Transaction::getAmount).reversed()
                                    .thenComparing(Transaction::getId))
                            .limit(topN)
                            .toList();

                    return new Snapshot(
                            agg.country,
                            agg.channel,
                            agg.total,
                            top
                    );
                }
        );
    }
}