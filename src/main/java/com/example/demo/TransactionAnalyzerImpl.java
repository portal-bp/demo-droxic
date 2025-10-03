package com.example.demo;

import org.springframework.boot.autoconfigure.pulsar.PulsarProperties;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


/**
 * An implementation of the TransactionAnalyzer interface.
 * The candidate needs to implement the `analyze` method.
 */
@Service
public class TransactionAnalyzerImpl implements TransactionAnalyzer {

    @Override
    public TransactionSummary analyze(List<Transaction> transactions) throws IllegalArgumentException, TransactionProcessingException {

        if (transactions == null) throw new IllegalArgumentException("Transactions can't be null");

        if (transactions.stream().anyMatch(t -> t.amount() == null)) {
            throw new TransactionProcessingException("Transaction amount cannot be null");
        }

        long totalCount = transactions.size();

        double totalValue = transactions.stream()
                .mapToDouble(Transaction::amount)
                .sum();

        Map<String, Double> totalValuePerUser = transactions.stream()
                .filter(u -> u.userId() != null)
                .collect(Collectors.groupingBy(
                        Transaction::userId,
                        Collectors.summingDouble(Transaction::amount)
                ));

        Map<String, Long> countPerCategory = transactions.stream()
                .filter(c-> c.category() != null)
                .collect(Collectors.groupingBy(
                        Transaction::category,
                        Collectors.counting()
                ));

        return new TransactionSummary(totalCount, totalValue, totalValuePerUser, countPerCategory);
    }
}