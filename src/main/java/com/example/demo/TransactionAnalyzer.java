package com.example.demo;

import java.util.List;

/**
 * An interface for a service that analyzes a list of transactions.
 */
public interface TransactionAnalyzer {

    /**
     * Analyzes a list of transactions and returns a summary.
     * @param transactions The list of transactions to analyze.
     * @return A TransactionSummary object containing the analysis results.
     */

    TransactionSummary analyze(List<Transaction> transactions);

}